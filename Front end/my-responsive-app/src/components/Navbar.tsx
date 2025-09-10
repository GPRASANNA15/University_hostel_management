import React, { useState } from 'react';
import {
  AppBar,
  Toolbar,
  Typography,
  Button,
  Box,
  IconButton,
  Drawer,
  List,
  ListItem,
  ListItemText,
  useTheme,
  useMediaQuery,
  Divider,
  Menu,
  MenuItem,
} from '@mui/material';
import { useSelector, useDispatch } from 'react-redux';
import { RootState } from '../redux/store';
import MenuIcon from '@mui/icons-material/Menu';
import AccountCircleIcon from '@mui/icons-material/AccountCircle';
import Brightness4Icon from '@mui/icons-material/Brightness4';
import Brightness7Icon from '@mui/icons-material/Brightness7';
import { Link as RouterLink, useNavigate } from 'react-router-dom';
import { logOut } from '../redux/userSlice';

interface NavbarProps {
  mode: 'light' | 'dark';
  toggleMode: () => void;
}

const Navbar: React.FC<NavbarProps> = ({ mode, toggleMode }) => {
  const theme = useTheme();
  const isMobile = useMediaQuery(theme.breakpoints.down('md'));
  const [drawerOpen, setDrawerOpen] = useState(false);
  const [anchorEl, setAnchorEl] = useState<null | HTMLElement>(null);

  const dispatch = useDispatch();
  const navigate = useNavigate();

  const user = useSelector((state: RootState) => state.user);
  const { role, userName } = user;

  const toggleDrawer = () => setDrawerOpen(!drawerOpen);
  const handleMenuOpen = (event: React.MouseEvent<HTMLElement>) => {
    setAnchorEl(event.currentTarget);
  };
  const handleMenuClose = () => {
    setAnchorEl(null);
  };
  const handleProfileClick = () => {
    navigate('/profile');
  };

  const handleLogout = () => {
    handleMenuClose();
    dispatch(logOut());
    navigate('/signin');
  };

  const notLoggedInItems = [
    { text: 'Sign Up', path: '/signup' },
    { text: 'Sign In', path: '/signin' },
  ];

  const commonMenus = [
    
    { text: 'Hostels', path: '/hostels' },
    {text:'Fees Management',path:'/fees'},
    {text:'Fee Rules Management',path:'/feeRules'},
    {text:'Payments',path:'/payments'}
  ];
  const studentMenus = [
    { text: 'My Applications', path: '/admissions' },
  ];

  const adminAndWardenMenus = [
    { text: 'Hostel Management', path: '/hostels/manage' },
    { text: 'Admissions', path: '/admissions' }
  ];
  const adminMenus = [
    { text: 'Users', path: '/users' },
    {text:'Payments',path:'/payments'}
  ];

  const loggedInItems = [
    ...commonMenus,
    ...(role === 'Admin' || role === 'Warden' ? adminAndWardenMenus : []),
    ...(role === 'Admin' ? adminMenus : []),
    ...(role === 'Student' ? studentMenus : []),
    { text: 'Support', path: '/support' }
  ];

  const navItems = role === '' ? notLoggedInItems : loggedInItems;

  return (
    <>
      <AppBar
        position="sticky"
        sx={{
          background: theme.palette.mode === 'dark' ? theme.palette.background.default : theme.palette.background.paper,
          color: theme.palette.text.primary,
          boxShadow: theme.palette.mode === 'dark' ? '0 2px 8px rgba(255, 255, 255, 0.1)' : '0 2px 8px rgba(0, 0, 0, 0.05)',
          zIndex: 1100,
        }}
      >
        <Toolbar>
          <Typography variant="h6" sx={{ fontWeight: 600, color: theme.palette.primary.main }}>
            🏠 Hostel Management
          </Typography>

          {isMobile ? (
            <Box sx={{ marginLeft: 'auto' }}>
              {/* Dark mode toggle in mobile */}
              <IconButton color="inherit" onClick={toggleMode}>
                {mode === 'dark' ? <Brightness7Icon /> : <Brightness4Icon />}
              </IconButton>

              {userName && (
                <IconButton color="inherit" onClick={handleMenuOpen}>
                  <AccountCircleIcon />
                </IconButton>
              )}
              <IconButton edge="end" color="inherit" onClick={toggleDrawer}>
                <MenuIcon />
              </IconButton>
            </Box>
          ) : (
            <Box display="flex" alignItems="center" sx={{ marginLeft: 'auto' }}>
              <IconButton onClick={toggleMode} color="inherit" sx={{ mr: 2 }}>
                {mode === 'dark' ? <Brightness7Icon /> : <Brightness4Icon />}
              </IconButton>

              {navItems.map((item) => (
                <Button
                  key={item.text}
                  component={RouterLink}
                  to={item.path}
                  sx={{
                    color: theme.palette.text.primary,
                    fontWeight: 500,
                    textTransform: 'none',
                    '&:hover': {
                      backgroundColor: theme.palette.action.hover,
                      borderRadius: 2,
                    },
                  }}
                >
                  {item.text}
                </Button>
              ))}

              {userName && (
                <>
                  <IconButton color="inherit" onClick={handleMenuOpen} sx={{ ml: 2 }}>
                    <AccountCircleIcon />
                  </IconButton>
                  <Typography variant="body1" sx={{ fontWeight: 500, ml: 1 }}>
                    Hi, {userName}
                  </Typography>
                </>
              )}
            </Box>
          )}
        </Toolbar>
      </AppBar>

      {/* Dropdown Menu */}
      <Menu
        anchorEl={anchorEl}
        open={Boolean(anchorEl)}
        onClose={handleMenuClose}
        anchorOrigin={{ vertical: 'bottom', horizontal: 'right' }}
        transformOrigin={{ vertical: 'top', horizontal: 'right' }}
      >
        <MenuItem onClick={handleLogout}>Logout</MenuItem>
      </Menu>

      {/* Mobile Drawer */}
      <Drawer anchor="right" open={drawerOpen} onClose={toggleDrawer}>
        <Box
          sx={{
            width: 250,
            backgroundColor: theme.palette.mode === 'dark' ? theme.palette.background.default : theme.palette.background.paper,
            height: '100%',
          }}
          role="presentation"
          onClick={toggleDrawer}
          onKeyDown={toggleDrawer}
        >
          <Box sx={{ padding: 2 }}>
            <Typography variant="h6" sx={{ fontWeight: 600 }}>
              Menu
            </Typography>
            <IconButton color="inherit" onClick={toggleMode} sx={{ mt: 1 }}>
              {mode === 'dark' ? <Brightness7Icon /> : <Brightness4Icon />}
            </IconButton>

            {userName && (
              <Box display="flex" alignItems="center" mt={1}>
                <AccountCircleIcon sx={{ mr: 1 }} />
                <Typography variant="body1" sx={{ fontWeight: 500 }}>
                  Hi, {userName}
                </Typography>
              </Box>
            )}
          </Box>
          <Divider />
          <List>
            {navItems.map((item) => (
              <ListItem
                button
                key={item.text}
                component={RouterLink}
                to={item.path}
                sx={{
                  '&:hover': {
                    backgroundColor: theme.palette.action.hover,
                  },
                  color: theme.palette.mode === 'dark' ? theme.palette.text.primary : theme.palette.text.secondary, // Set the text color based on the theme
                }}
              >
                <ListItemText primary={item.text} />
              </ListItem>
            ))}
            {userName && (
              <>
                <Divider />
                <ListItem button onClick={handleLogout}>
                  <ListItemText primary="Logout" />
                </ListItem>
              </>
            )}
          </List>
        </Box>
      </Drawer>
    </>
  );
};

export default Navbar;
