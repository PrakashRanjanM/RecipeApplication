import '@epam/uui-components/styles.css';
import '@epam/uui/styles.css';
import '@epam/assets/theme/theme_loveship.scss';

import { StrictMode } from "react";
import { createRoot } from 'react-dom/client';

import { App } from './App';

function initApp() {
    const root = createRoot(window.document.getElementById('root') as Element);
    root.render(
        <StrictMode>
            <App/>
        </StrictMode>
    );
}

initApp();
