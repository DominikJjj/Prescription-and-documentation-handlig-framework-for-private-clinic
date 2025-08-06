import React, { useEffect, useState } from 'react';
import './PeselVerification.css';

export default function PeselVerification({ patientId, onVerified, onExit }) {
    const [pacjent, setPacjent] = useState(null);
    const [maskIndex, setMaskIndex] = useState(null);
    const [inputValue, setInputValue] = useState('');
    const [attemptsLeft, setAttemptsLeft] = useState(3);
    const [stage, setStage] = useState('verify');

    useEffect(() => {
        fetch(`/api/gui/pacjent/${patientId}`)
            .then(res => {
                if (!res.ok) throw new Error(res.statusText);
                return res.json();
            })
            .then(dto => {
                setPacjent(dto);
                setMaskIndex(Math.floor(Math.random() * dto.pesel.length));
            })
            .catch(console.error);
    }, [patientId]);

    if (!pacjent) return <div className="center">Ładowanie…</div>;

    const pesel = pacjent.pesel;

    const handleSubmit = e => {
        e.preventDefault();
        if (!/^[0-9]$/.test(inputValue)) return;
        const left = attemptsLeft - 1;
        setAttemptsLeft(left);
        if (inputValue === pesel[maskIndex]) {
            onVerified();
        } else {
            setStage(left > 0 ? 'retry' : 'blocked');
        }
    };

    if (stage === 'retry') {
        return (
            <div className="container">
                <header className="header2">
                    <button onClick={onExit} className="back-button">←</button>
                    <h1 className="title">Błąd</h1>
                </header>
                <div className="center">
                    <div className="error-toast">Błędna cyfra!</div>
                    <button onClick={() => setStage('verify')} className="retry-button">Spróbuj ponownie</button>
                    <span className="attempt-badge">{attemptsLeft} prób pozostało</span>
                </div>
                <button onClick={onExit} className="exit-button2">Anuluj</button>
            </div>
        );
    }

    if (stage === 'blocked') {
        return (
            <div className="container">
                <header className="header2">
                    <button onClick={onExit} className="back-button">←</button>
                    <h1 className="title">Błąd</h1>
                </header>
                <div className="center">
                    <div className="blocked-toast">
                        Wpisałeś błędną cyfrę!<br />Brak kolejnych prób!<br />Opuść wyszukiwanie.
                    </div>
                </div>
                <button onClick={onExit} className="exit-button2">Anuluj</button>
            </div>
        );
    }

    return (
        <div className="container">
            <header className="header">
                <button onClick={onExit} className="back-button">←</button>
                <h1 className="title">Weryfikacja pacjenta</h1>
            </header>

            <div className="patient-info">{pacjent.imie} {pacjent.nazwisko}</div>
            <div className="instruction">Wprowadź brakującą liczbę w PESELu</div>

            <form onSubmit={handleSubmit} className="center">
                <div className="pesel-row">
                    {pesel.split('').map((digit, idx) => (
                        idx === maskIndex ? (
                            <input
                                key={idx}
                                value={inputValue}
                                onChange={e => setInputValue(e.target.value)}
                                maxLength={1}
                                className="input-box"
                            />
                        ) : (
                            <div key={idx} className="digit-box">{digit}</div>
                        )
                    ))}
                </div>
                <button type="submit" className="verify-button">Weryfikuj</button>
            </form>

            <button onClick={onExit} className="exit-button">Wyjdź</button>
        </div>
    );
}