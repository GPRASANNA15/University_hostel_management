import { Box, Tabs,Tab, Typography, useTheme, Paper } from "@mui/material"
import HostelsCRUD from "./hostelsCRUD";
import Rooms from "./rooms";
import { useState } from "react";


const HostelManagement: React.FC=()=>
{
    const [activeTab,setActiveTab]=useState(0)
    const theme=useTheme();
    console.log("active tab:",activeTab)
    return (
        <Box sx={{ p: 2 }}>
          <Paper 
            elevation={3} 
            sx={{ 
              bgcolor: theme.palette.background.paper, 
              borderRadius: 2 
            }}
          >
            <Tabs
              value={activeTab}
              onChange={(e, newValue) => setActiveTab(newValue)}
              indicatorColor="primary"
              textColor="inherit"
              variant="scrollable"
              scrollButtons="auto"
              sx={{
                borderBottom: `1px solid ${theme.palette.divider}`,
                px: 2,
              }}
            >
              <Tab label="Hostels" />
              <Tab label="Rooms" />
            </Tabs>
            <Box sx={{ p: 2 }}>
              {activeTab === 0 && <HostelsCRUD />}
              {activeTab === 1 && <Rooms />}
            </Box>
          </Paper>
        </Box>
      );
};
export default HostelManagement;