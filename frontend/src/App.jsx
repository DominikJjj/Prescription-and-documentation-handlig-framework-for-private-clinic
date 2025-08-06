import React, { useState } from 'react'
import PeselVerification from './components/PeselVerification'
import RoleSelection from "./components/RoleSelection.jsx";
import PrescriptionList from "./components/PrescriptionList.jsx";
import FilterPatients from './components/FilterPatients'
import AdvancedPatientList from "./components/AdvancedPatientList.jsx";

function App() {
    const [verified, setVerified] = useState(false)
    const patientId = 1
    const [role, setRole] = useState(null);
    const [filters,  setFilters]  = useState(null)

    const reset = () => {
        setVerified(false);
        setRole(null);
        setFilters(null);
    }
    if (!role){
        return <RoleSelection
            onSelect={r => setRole(r)}
            onExit={reset}/>
    }

    if (role === 'pacjent'){
        if (!verified) {
            return (
                <PeselVerification
                    patientId={patientId}
                    onVerified={() => setVerified(true)}
                    onExit={reset}
                />
            )
        }
        if (verified){
            return(
                <PrescriptionList
                    patientId={patientId}
                    onBack={reset}
                />
                )
        }
    }else{
        if (!filters){
            return (
                <FilterPatients
                    onSearch={f => {setFilters(f)}}
                    onExit={reset}
                />
            )
        }

        if (filters){
            return (
                <AdvancedPatientList
                    filters={filters}
                    onBack={() => setFilters(null)}
                    onExit={reset}
                />
            )
        }
    }

}

export default App
