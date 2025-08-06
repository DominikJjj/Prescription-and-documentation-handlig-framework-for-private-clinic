import React, { useEffect, useState } from 'react'
import './PrescriptionList.css'

export default function PrescriptionList({ patientId, onBack }) {
    const [prescriptions, setPrescriptions] = useState(null)
    const [error, setError] = useState('')

    useEffect(() => {
        async function loadAll() {
            try {
                const wRes = await fetch(`/api/gui/pacjent/${patientId}/wizyty`)
                if (!wRes.ok) throw new Error('Błąd ładowania wizyt')
                const visits = await wRes.json()

                const prescWithIds = await Promise.all(
                    visits.map(async v => {
                        const rRes = await fetch(
                            `/api/gui/recepta/${v.recepta_id}/przepisaneLeki`
                        )
                        if (!rRes.ok) throw new Error('Błąd leków dla recepty ' + v.recepta_id)
                        const entries = await rRes.json()
                        return { receptaId: v.recepta_id, entries }
                    })
                )

                const prescFull = await Promise.all(
                    prescWithIds.map(async rx => {
                        const meds = await Promise.all(
                            rx.entries.map(async e => {
                                const mRes = await fetch(`/api/gui/lek/${e.lek_id}`)
                                if (!mRes.ok) throw new Error('Błąd leku ' + e.lek_id)
                                return await mRes.json()
                            })
                        )
                        return { receptaId: rx.receptaId, meds }
                    })
                )

                setPrescriptions(prescFull)
            } catch (e) {
                setError(e.message)
            }
        }
        loadAll()
    }, [patientId])

    if (error) {
        return (
            <div className="presc-container">
                <button onClick={onBack} className="presc-back">←</button>
                <div className="presc-error">Błąd: {error}</div>
            </div>
        )
    }
    if (!prescriptions) {
        return (
            <div className="presc-container">
                <div className="presc-loading">Ładowanie recept…</div>
            </div>
        )
    }

    return (
        <div className="presc-container">
            <header className="presc-header">
                <button onClick={onBack} className="presc-back">←</button>
                <h1 className="presc-title">
                    Lista recept wraz z lekami dla pacjenta #{patientId}
                </h1>
            </header>

            <ul className="presc-list">
                {prescriptions.map(rx => (
                    <li key={rx.receptaId} className="presc-item">
                        <div className="presc-pill presc-pill--header">
                            <span className="pill-icon">☰</span>
                            Recepta id: {rx.receptaId}
                        </div>
                        {rx.meds.map((med, i) => (
                            <div key={med.lek_id} className="presc-pill presc-pill--med">
                                Lek nr. {i + 1} : {med.nazwa} – wyprodukowano przez: {med.producent}
                            </div>
                        ))}
                    </li>
                ))}
            </ul>

            <button onClick={onBack} className="presc-exit">Wyjdź</button>
        </div>
    )
}
