const express = require('express');
const app = express();
const port = process.env.PORT || 5000;

app.get('/api/node/health', (req, res) => res.json({ service: 'node', status: 'ok' }));
app.get('/api/node/tasks', (req, res) => {
  res.json([{ id: 1, title: 'Node Task' }]);
});

app.listen(port, () => console.log(`Node backend listening on ${port}`));
