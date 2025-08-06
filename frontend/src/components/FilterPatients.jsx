import React, { useState } from 'react'
import './FilterPatients.css'

export default function FilterPatients({ onSearch, onExit }) {
    const [filters, setFilters] = useState({
        chronic: '',
        city: '',
        pesel: '',
        surname: '',
        onlyLiving: false
    })

    const handleChange = e => {
        const { name, value } = e.target
        setFilters(f => ({ ...f, [name]: value }))
    }

    const toggleLiving = () =>
        setFilters(f => ({ ...f, onlyLiving: !f.onlyLiving }))

    const handleSearch = () => onSearch(filters)

    return (
        <div className="filter-container">
            <header className="filter-header">
                <button onClick={onExit} className="filter-back">←</button>
                <h1 className="filter-title">Filtrowanie pacjentów</h1>
            </header>

            <div className="filter-grid">
                <div className="filter-group">
                    <label className="filter-label">Przewlekłe choroby i alergie</label>
                    <input
                        name="chronic"
                        value={filters.chronic}
                        onChange={handleChange}
                        className="filter-input"
                        placeholder="Wpisz tekst tutaj"
                    />
                </div>

                <div className="filter-group">
                    <label className="filter-label">Miasto</label>
                    <input
                        name="city"
                        value={filters.city}
                        onChange={handleChange}
                        className="filter-input"
                        placeholder="Wpisz tekst tutaj"
                    />
                </div>

                <div className="filter-group filter-toggle-group" onClick={toggleLiving}>
                    <label className="filter-label toggle-label">Tylko żywi pacjenci</label>
                    <div className="toggle-switch">
                        <div className={`toggle-thumb${filters.onlyLiving ? ' on' : ''}`} />
                    </div>
                </div>

                <div className="filter-group">
                    <label className="filter-label">PESEL</label>
                    <input
                        name="pesel"
                        value={filters.pesel}
                        onChange={handleChange}
                        className="filter-input"
                        placeholder="Wpisz tekst tutaj"
                    />
                </div>

                <div className="filter-group">
                    <label className="filter-label">Nazwisko</label>
                    <input
                        name="surname"
                        value={filters.surname}
                        onChange={handleChange}
                        className="filter-input"
                        placeholder="Wpisz tekst tutaj"
                    />
                </div>
            </div>

            <button onClick={onExit} className="filter-exit">Wyjdź</button>
            <button onClick={handleSearch} className="filter-search">
                Wyszukaj pacjentów
            </button>
        </div>
    )
}
