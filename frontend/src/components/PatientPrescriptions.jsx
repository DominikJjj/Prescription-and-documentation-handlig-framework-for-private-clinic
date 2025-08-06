import React, { useEffect, useState } from 'react'
import './PatientPrescriptions.css'

export default function PatientPrescriptions({ patientId }) {
    const [prescriptions, setPrescriptions] = useState(null)
    const [error, setError] = useState('')

    useEffect(() => {
        async function loadAll() {
            try {
                const wRes = await fetch(`/api/gui/pacjent/${patientId}/wizyty`)
                if (!wRes.ok) throw new Error('Błąd wizyt')
                const visits = await wRes.json()

                const prescWithIds = await Promise.all(
                    visits.map(async v => {
                        const rRes = await fetch(
                            `/api/gui/recepta/${v.recepta_id}/przepisaneLeki`
                        )
                        if (!rRes.ok) throw new Error('Błąd wpisów leków')
                        const entries = await rRes.json()
                        return { receptaId: v.recepta_id, entries }
                    })
                )

                const full = await Promise.all(
                    prescWithIds.map(async rx => {
                        const meds = await Promise.all(
                            rx.entries.map(async e => {
                                const mRes = await fetch(`/api/gui/lek/${e.lek_id}`)
                                if (!mRes.ok) throw new Error('Błąd leku')
                                return await mRes.json()
                            })
                        )
                        return { receptaId: rx.receptaId, meds }
                    })
                )

                setPrescriptions(full)
            } catch (e) {
                setError(e.message)
            }
        }
        loadAll()
    }, [patientId])

    if (error) {
        return <div className="pp-error">Błąd: {error}</div>
    }
    if (!prescriptions) {
        return <div className="pp-loading">Ładowanie recept…</div>
    }

    return (
        <ul className="pp-list">
            {prescriptions.map(rx => (
                <li key={rx.receptaId} className="pp-item">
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
    )
}
