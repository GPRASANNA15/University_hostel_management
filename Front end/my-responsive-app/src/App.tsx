import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Navbar from './components/Navbar';
import Home from './pages/Home';
import SignUp from './pages/signup';
import SignIn from './pages/signin';
import Hostels from './pages/hostelsList';
import Rooms from './pages/rooms';
import Admissions from './pages/admissions';
import FeeManagement from './pages/feeManagement';
import FeeRuleManagement from './pages/feeManagementRule';
import Payments from './pages/payment';
import RoomsV2 from './pages/roomsTwo';
import HostelsList from './pages/hostelsList';
import ApplyAdmission from './pages/applyAdmission';
import HostelsCRUD from './pages/hostelsCRUD';
import HostelManagement from './pages/manageHostels';
import Support from './pages/support';
import { ProtectedService } from './services/protectedService';

interface AppProps {
  mode: 'light' | 'dark';
  toggleMode: () => void;
}

const App: React.FC<AppProps> = ({ mode, toggleMode }) => {
  return (
    <Router>
      <Navbar mode={mode} toggleMode={toggleMode} />
      <Routes>
        <Route path="/signup" element={<SignUp />} />
        <Route path="/signin" element={<SignIn />} />
        <Route path="/support" element={<Support />} />

        <Route element={<ProtectedService />}>
          <Route path="/" element={<Home />} />
          <Route path="/hostels" element={<HostelsList />} />
          {/* <Route path="/rooms" element={<Rooms />} /> */}
          <Route path="/admissions" element={<Admissions />} />
          <Route path="/fees" element={<FeeManagement />} />
          <Route path="/feeRules" element={<FeeRuleManagement />} />
          <Route path="/payments" element={<Payments />} />
          <Route path="/rooms" element={<Rooms />} />
          <Route path="/hostels/apply" element={<ApplyAdmission />} />
          <Route path="/hostelsCRUD" element={<HostelsCRUD />} />
          <Route path="/hostels/manage" element={<HostelManagement />} />
        </Route>


      </Routes>
    </Router>
  );
};

export default App;
