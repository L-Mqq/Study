package org.mycode.Hash;

public class MinSwap {
    //时间复杂度 O(n)  空间复杂度 O(1)
    public int minSwaps(int[] array){
        if (array == null || array.length == 0){
            return 0;
        }

        int oneNum = 0;
        for (int i= 0; i <array.length;i++){
            if (array[i] == 1){
                oneNum++;
            }
        }

        if (oneNum == 0 || oneNum == 1){
            return 0;
        }

        int zeroNum = 0;
        int left = 0;  //窗口第一个元素
        int right = oneNum - 1;  //窗口最后一个元素
        for (int i = 0;i < oneNum;i++){
            if (array[i] == 0){
                zeroNum++;
            }
        }

        int minSwap = zeroNum;
        while (right < array.length - 1){
            if (array[left] == 0){
                zeroNum--;
            }

            left++;
            right++;

            if ( array[right] == 0){
                zeroNum++;
            }

            if (zeroNum < minSwap){
                minSwap = zeroNum;
            }
        }

        return minSwap ;
    }

    public int minSwapsTest(int[] array){
        if (array == null || array.length == 0){
            return 0;
        }

        int ones = 0;
        for (int i = 0;i < array.length;i++){
            if (array[i] == 1){
                ones++;
            }
        }
        if (ones == 0 || ones == 1){
            return 0;
        }

        int left= 0;
        int right = 0;
        int zeroInWindow = 0;
        int minSwap = Integer.MAX_VALUE;
        for (right = 0;right < array.length;right++){
            //从一开始就不断右移 判断移进来的是不是 0
            if (array[right] == 0){
                zeroInWindow++;
            }

            //长度等于固定窗口
            if (right - left + 1 == ones){

                //更新交换次数
                minSwap = Math.min(minSwap,zeroInWindow);

                //判断左边移除是不是0
                if (array[left] == 0){
                    zeroInWindow--;
                }

                //移除左边，为下一次循环做准备
                left++;
            }
        }
        return minSwap;
    }

    //最小交换次数
    public int myMinSwap(int[] array){
        if (array == null || array.length == 0){
            return -1;
        }

        int onesNum = 0;
        for (int i = 0;i < array.length;i++){
            if (array[i] == 1){
                onesNum++;
            }
        }

        if (onesNum == 0 || onesNum == 1){
            return 0;
        }

//        10101010
        int left = 0;
        int zerosInWindow = 0;
        int min = Integer.MAX_VALUE;
        for (int right = 0; right < array.length;right++){
            if (array[right] == 0){
                zerosInWindow++;
            }

            if (right - left + 1 == onesNum){
                min = Math.min(min,zerosInWindow);

                if (array[left] == 0){
                    zerosInWindow--;
                }
                left++;
            }
        }

        return min;
    }

    public static void main(String[] args) {
        System.out.println("min swap");
        MinSwap solution = new MinSwap();

        // 测试1：题目示例
        int[] arr1 = {1, 1, 0, 1, 1, 0, 0, 1};
        System.out.println(solution.myMinSwap(arr1)); // 1

        // 测试2：所有1已经连续
        int[] arr2 = {1, 1, 1, 0, 0};
        System.out.println(solution.myMinSwap(arr2)); // 0

        // 测试3：1分散排列
        int[] arr3 = {1, 0, 1, 0, 1};
        System.out.println(solution.myMinSwap(arr3)); // 1

        // 测试4：全部是1
        int[] arr4 = {1, 1, 1, 1};
        System.out.println(solution.myMinSwap(arr4)); // 0

        // 测试5：全部是0
        int[] arr5 = {0, 0, 0, 0};
        System.out.println(solution.myMinSwap(arr5)); // 0

        // 测试6：只有一个1
        int[] arr6 = {0, 0, 1, 0, 0};
        System.out.println(solution.myMinSwap(arr6)); // 0

        // 测试7：只有一个0
        int[] arr7 = {1, 1, 0, 1, 1};
        System.out.println(solution.myMinSwap(arr7)); // 1

        // 测试8：1集中在末尾
        int[] arr8 = {0, 0, 0, 1, 1, 1};
        System.out.println(solution.myMinSwap(arr8)); // 0

        // 测试9：交替排列
        int[] arr9 = {1, 0, 1, 0, 1, 0, 1};
        System.out.println(solution.myMinSwap(arr9)); // 2

        // 测试10：较长数组
        int[] arr10 = {0, 1, 0, 0, 1, 1, 0, 1, 0, 1};
        System.out.println(solution.myMinSwap(arr10)); // 2
    }
}
