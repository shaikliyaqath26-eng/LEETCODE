/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* deleteDuplicates(struct ListNode* head) {
    if(head==NULL){
        return head;
    }
    struct ListNode *temp1=head;
    struct ListNode *temp2=head->next;
    while(temp2!=NULL){
        if(temp1->val==temp2->val){
            temp1->next=temp2->next;
            free(temp2);
            temp2=temp1->next;
        }
        else{
            temp1=temp2;
            temp2=temp2->next;
        }
    }
    return head;
}