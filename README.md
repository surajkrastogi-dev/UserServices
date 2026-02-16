#. if any error of pull request rule voilation due to add the secret and password in the commit then use these git command 

git checkout --orphan clean-main 
git rm -rf --cached . 
git add . 
git commit -m "Clean config: remove all secrets and use env variables" 
git branch -D main 
git branch -m main 
git push -u origin main --force
