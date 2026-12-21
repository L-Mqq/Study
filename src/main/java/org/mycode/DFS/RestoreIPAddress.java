package org.mycode.DFS;


import java.util.ArrayList;
import java.util.List;

public class RestoreIPAddress {

    public List<String> restoreIPAddress(String s){
        List<String> result = new ArrayList<>();

        if (s == null || s.length() < 4){
            return result;
        }

        findSegment(s,0,0,new ArrayList<>(),result);

        return result;
    }

    //segment当前的ip段数 cur当前的ip
    private void findSegment(String s,int index,int segment,List<String> cur,List<String> result){

        //递归结束条件
      if (segment == 4){
          if (index == s.length()){
              result.add(String.join(".",cur));
          }
          return;
      }


      //剪枝处理 提前判断剩下的字符串个数是否符合条件
        if (s.length() - index < (4 - segment) || s.length() - index > (4 - segment) * 3){
            return;
        }

        //截取 字符串 1,2,3位
        for (int i = 1;i < 4 && index + i <= s.length();i++){
            //判断字符串是不是合法的
            //合法的话把这个字符串加入cur
            String segmentStr = s.substring(index,index + i);
            if (isValid(segmentStr)){
                cur.add(segmentStr);
                findSegment(s,index + i,segment + 1,cur,result);
                cur.remove(cur.size() - 1);
            }
        }
    }

    //判断 部分是否合法
    private boolean isValid(String s){
        if ((s.length() > 1 && s.charAt(0) == '0') || Integer.parseInt(s) < 0 || Integer.parseInt(s) > 255 ){
            return false;
        }

        return true;
    }


    public static void main(String[] args) {
        System.out.println("ip address");

        RestoreIPAddress solution = new RestoreIPAddress();

        // 测试1：题目示例
        String s1 = "25525511135";

        // 测试2：全部为0
        String s2 = "0000";

        // 测试3：存在多种划分方式
        String s3 = "101023";

        // 测试4：存在前导零
        String s4 = "010010";

        // 测试5：无法组成合法IP
        String s5 = "999999999999";

        // 测试6：长度不足
        String s6 = "123";

        // 测试7：每段只有一位
        String s7 = "1111";

        System.out.println("测试1：" + solution.restoreIPAddress(s1));
        System.out.println("测试2：" + solution.restoreIPAddress(s2));
        System.out.println("测试3：" + solution.restoreIPAddress(s3));
        System.out.println("测试4：" + solution.restoreIPAddress(s4));
        System.out.println("测试5：" + solution.restoreIPAddress(s5));
        System.out.println("测试6：" + solution.restoreIPAddress(s6));
        System.out.println("测试7：" + solution.restoreIPAddress(s7));
    }
}
