from flask import Flask, jsonify
import os
app = Flask(__name__)

@app.route('/api/python/health')
def health():
    return jsonify(service='python', status='ok')

@app.route('/api/python/tasks')
def tasks():
    return jsonify([{"id":1,"title":"Python Task"}])

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=int(os.environ.get('PORT', 5001)))
