import React, { StrictMode, useState, useMemo } from 'react';
import ReactDOM from 'react-dom/client';
import './index.css';
import App from './App';
import { Provider } from 'react-redux';
import { store } from './redux/store';
import { ThemeProvider, CssBaseline } from '@mui/material';
import { getTheme } from './styles/theme'; // 👈 import the function

const Main = () => {
  const [mode, setMode] = useState<'light' | 'dark'>('light');
  const theme = useMemo(() => getTheme(mode), [mode]);

  const toggleMode = () => {
    setMode((prev) => (prev === 'light' ? 'dark' : 'light'));
  };

  return (
    <StrictMode>
      <ThemeProvider theme={theme}>
        <CssBaseline />
        <Provider store={store}>
          <App mode={mode} toggleMode={toggleMode} />
        </Provider>
      </ThemeProvider>
    </StrictMode>
  );
};

ReactDOM.createRoot(document.getElementById('root')!).render(<Main />);
