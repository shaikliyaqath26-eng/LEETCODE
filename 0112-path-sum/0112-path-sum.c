/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     struct TreeNode *left;
 *     struct TreeNode *right;
 * };
 */
bool hasPathSum(struct TreeNode* root, int targetSum) {
    if(root==NULL){
        return false;
    }
    int rem=targetSum-root->val;
    if(root->left==NULL&&root->right==NULL){
        return rem==0;
    }
    return hasPathSum(root->left,rem)||hasPathSum(root->right,rem);
}