bool isValid(char* s) {
    int n=strlen(s);
    if(n%2==1) return false;
    char st[n];
    int top=-1;
    for(int i=0;i<n;i++){
        char ch=s[i];
        if(ch=='{'||ch=='['||ch=='('){
            st[++top]=ch;
        }
        else{
            if(top==-1){
                return false;
            }
            if((st[top]=='{'&& ch=='}')||
            st[top]=='(' && ch==')'||st[top]=='[' &&ch==']'){
                top--;
            }
            else{
                return false;
            }
        }
    }
    return top==-1;
}