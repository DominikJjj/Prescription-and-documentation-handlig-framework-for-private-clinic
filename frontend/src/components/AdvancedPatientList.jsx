import React, { useEffect, useState } from 'react'
import PatientPrescriptions from './PatientPrescriptions'
import './AdvancedPatientList.css'

export default function AdvancedPatientList({ filters, onBack, onExit }) {
    const [patients, setPatients] = useState(null)
    const [error, setError] = useState('')

    useEffect(() => {
        ;(async () => {
            try {
                const params = new URLSearchParams()
                if (filters.chronic)  params.append('choroby', filters.chronic)
                if (filters.city) params.append('miasto', filters.city)
                if (filters.pesel) params.append('pesel', filters.pesel)
                if (filters.surname) params.append('nazwisko', filters.surname)
                params.append('zywi', filters.onlyLiving)

                const res = await fetch(`/api/gui/pacjenci/zaawansowane?${params}`)
                if (!res.ok) throw new Error(res.statusText)
                const list = await res.json()

                const withRx = await Promise.all(
                    list.map(async p => {
                        const wRes = await fetch(`/api/gui/pacjent/${p.id}/wizyty`)
                        if (!wRes.ok) throw new Error(`Błąd ładowania wizyt pacjenta ${p.id}`)
                        const visits = await wRes.json()
                        return visits.length > 0 ? p : null
                    })
                )
                const filtered = withRx.filter(p => p !== null)

                setPatients(filtered)
            } catch (e) {
                setError(e.message)
            }
        })()
    }, [filters])

    if (error) {
        return (
            <div className="adv-container">
                <header className="adv-header error">
                    <button onClick={onBack} className="adv-back">←</button>
                    <h1 className="adv-title">Błąd</h1>
                </header>
                <div className="adv-center">
                    <div className="adv-error-toast">Błąd: {error}</div>
                </div>
                <button onClick={onExit} className="adv-exit">Anuluj</button>
            </div>
        )
    }

    if (patients === null) {
        return (
            <div className="adv-container">
                <div className="adv-loading">Ładowanie pacjentów…</div>
            </div>
        )
    }

    if (patients.length === 0) {
        return (
            <div className="adv-container">
                <header className="adv-header error">
                    <button onClick={onBack} className="adv-back">←</button>
                    <h1 className="adv-title">Błąd</h1>
                </header>
                <div className="adv-center">
                    <div className="adv-error-toast">
                        Podałeś błędne dane!<br/>
                        Brak rekordów!
                    </div>
                    <button onClick={onBack} className="adv-retry">
                        Spróbuj ponownie
                    </button>
                </div>
                <button onClick={onExit} className="adv-exit">Anuluj</button>
            </div>
        )
    }

    return (
        <div className="adv-container">
            <header className="adv-header">
                <button onClick={onBack} className="adv-back">←</button>
                <h1 className="adv-title">Lista pacjentów wraz z receptami</h1>
                <button onClick={onExit} className="adv-close">✕</button>
            </header>

            <ul className="adv-list">
                {patients.map(p => (
                    <li key={p.id} className="adv-item">
                        <div className="adv-pill adv-pill--patient">
                            <span className="pill-icon">☰</span>
                            {p.imie} {p.nazwisko}
                        </div>
                        <PatientPrescriptions patientId={p.id} />
                    </li>
                ))}
            </ul>

            <button onClick={onExit} className="adv-exit">Wyjdź</button>
        </div>
    )
}
