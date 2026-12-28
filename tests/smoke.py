import time,json,urllib.request,urllib.error
base='http://127.0.0.1:8080'; path='/api/students'
op=urllib.request.build_opener(urllib.request.ProxyHandler({}))
def req(path,method='GET',obj=None,expect=200):
 data=json.dumps(obj).encode() if obj is not None else None
 request=urllib.request.Request(base+path,data=data,method=method,headers={'Content-Type':'application/json'})
 try: r=op.open(request,timeout=8)
 except urllib.error.HTTPError as e: r=e
 with r:
  body=r.read();print(method,path,r.status,body.decode()[:350],flush=True)
  assert r.status==expect,(path,r.status,body)
  return json.loads(body) if body else None
for i in range(30):
 try:
  docs=req('/v3/api-docs');break
 except Exception:
  if i==29: raise
  time.sleep(1)
assert set(docs['paths'])=={path,path+'/{id}'}
assert req(path)==[]
sara={'firstName':'Sara','lastName':'El Amrani','email':'sara.elamrani@example.com','major':'Informatique','age':21}
youssef={'firstName':'Youssef','lastName':'Alaoui','email':'youssef.alaoui@example.com','major':'Mathématiques','age':20}
s=req(path,'POST',sara,201);y=req(path,'POST',youssef,201)
assert len(req(path))==2
assert req(path+'/'+str(s['id']))==s
modified={**youssef,'email':'youssef.new@example.com','major':'Data Science','age':21}
assert req(path+'/'+str(y['id']),'PUT',modified)=={'id':y['id'],**modified}
req(path,'POST',sara,409)
r=req(path,'POST',{**sara,'email':'invalide','age':15},400);assert set(r['errors'])=={'email','age'}
req(path+'/'+str(y['id']),'DELETE',expect=204)
req(path+'/'+str(y['id']),expect=404)
req(path+'/'+str(y['id']),'DELETE',expect=404)
assert len(req(path))==1
print('Tests HTTP réussis : CRUD, validation, doublon, 404.',flush=True)
