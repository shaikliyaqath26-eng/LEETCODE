struct ListNode* deleteMiddle(struct ListNode* head){
    int n=0;
    struct ListNode *temp=head;
    while(temp!=NULL){
        n++;
        temp=temp->next;
    }
    struct ListNode *temp1=head,*temp2=head;
    if(n==1){
        return NULL;
    }
    int i=0;
    while(i<n/2){
        temp2=temp1;
        temp1=temp1->next;
        i++;
    }
    temp2->next=temp1->next;
    return head;
}