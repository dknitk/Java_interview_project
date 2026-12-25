package com.interview.year2026.arris;

import java.util.ArrayList;
import java.util.List;

public class ReverseKEasy {

    public static void main(String[] args) {
        System.out.println(reverseKGroup(new ListNode(0), 3));
    }
    public static ListNode reverseKGroup(ListNode head, int k){
        List<Integer> values = new ArrayList<>();
        ListNode cur = head;
        while(cur != null){
            values.add(cur.val);
            cur = cur.next;
        }
        for(int i = 0; i + k <= values.size(); i += k){
            int l = i, r = i + k - 1;
            while (l < r){
                int tmp = values.get(l);
                values.set(l, values.get(r));
                values.set(r, tmp);
                l++;
                r--;
            }
        }
        ListNode dummy = new ListNode(0);
        cur = dummy;
        for (int v : values){
            cur.next = new ListNode(v);
            cur = cur.next;
        }
        return dummy.next;
    }
}
