import React from 'react'
import './RoleSelection.css'

export default function RoleSelection({ onSelect, onExit }) {
    return (
        <div className="container">
            <header className="header">
                <button onClick={onExit} className="back-button">←</button>
                <h1 className="title">Jako kto używasz systemu?</h1>
            </header>

            <div className="center">
                <div className="role-row">
                    <button
                        type="button"
                        className="role-button"
                        onClick={() => onSelect('pacjent')}
                    >
                        Pacjent
                    </button>
                    <button
                        type="button"
                        className="role-button"
                        onClick={() => onSelect('pracownik')}
                    >
                        Pracownik
                    </button>
                </div>
            </div>

            <button onClick={onExit} className="exit-button">Wyjdź</button>
        </div>
    )
}
