/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* removeNthFromEnd(struct ListNode* head, int n)
{
   struct ListNode *temp1=head,*temp2=head;
   for(int i=0;i<n;i++){
      temp1=temp1->next;
   }
   if(temp1==NULL){
    return head->next;
   }
   while(temp1->next!=NULL){
    temp1=temp1->next;
    temp2=temp2->next;
   }
   temp2->next=temp2->next->next;
   return head;
}