package arrays

fun merge(nums1: IntArray, m: Int, nums2: IntArray, n: Int) {

    var p1 = m - 1
    var p2 = n - 1
    var p = m + n - 1

    while (p1 >= 0 && p2 >= 0) {
        if (nums1[p1] > nums2[p2]) {

            nums1[p] = nums1[p1]
            p1--
        } else {
            nums1[p] = nums2[p2]
            p2--
        }
        p--
    }

    while (p2 >= 0) {
        nums1[p] = nums2[p2]
        p2--
        p--
    }
}

fun plusOne(digits: IntArray): IntArray {

    for (i in digits.size - 1 downTo 0) {
        //println("##DATA ${digits[i]}")
        if (digits[i] < 9) {
            digits[i] = digits[i] + 1
            return digits
        }
        digits[i] = 0
    }

    val result = IntArray(digits.size + 1)
    result[0] = 1
    return result
}

fun lengthOfLastWord(s: String): Int {
    var length = 0
    var i = s.length - 1

    while (i >= 0 && s[i] == ' ') {
        i--
    }

    while (i >= 0 && s[i] != ' ') {
        length++
        i--
    }

    return length
}

fun searchInsert(nums: IntArray, target: Int): Int {
    if (nums.isEmpty()) return 0
    var k = 0
    for (i in 0..<nums.size) {
        if (nums[i] in (target + 1)..<target) {
            nums[k] = target
        }
        k++
    }
    return k
}

fun removeElement(nums: IntArray, `val`: Int): Int {
    if (nums.isEmpty()) return 0
    var k = 0
    for (i in 0..<nums.size) {
        if (nums[i] != `val`) {
            nums[k] = nums[i]
            k++
        }
    }
    return k
}

fun removeDuplicates(nums: IntArray): Int {
    if (nums.isEmpty()) return 0

    var k = 1  // Pointer to track the position of the next unique element

    for (i in 1 until nums.size) {
        if (nums[i] != nums[i - 1]) {  // Compare with the previous element
            nums[k] = nums[i]         // Move the unique element to the front
            k++                       // Increment the count of unique elements
        }
    }

    return k  // Return the count of unique elements
}

fun isValid(s: String): Boolean {

    val stack = mutableListOf<Char>()

    for (i in 0..<s.length) {
        if (s[i] == '(' || s[i] == '{' || s[i] == '[') {
            stack.add(s[i])
        } else {
            if (stack.isEmpty().not() && (stack.last() == '(' && s[i] == ')'
                        || stack.last() == '{' && s[i] == '}'
                        || stack.last() == '[' && s[i] == ']'
                        )
            ) {
                stack.removeAt(stack.size - 1)
            } else {
                return false
            }
        }
    }
    return stack.isEmpty()
}

fun longestCommonPrefix(strs: Array<String>): String {
    if (strs.isEmpty()) return ""

    var strItem = strs[0]

    for (i in 1..strs.size - 1) {
        while (strs[i].startsWith(strItem).not()) {
            strItem = strItem.substring(0, strItem.length - 1)
            if (strItem.isEmpty()) return ""
        }
    }
    return strItem
}

fun twoSum(nums: IntArray, target: Int): IntArray {
    val map = mutableMapOf<Int, Int>()
    for (i in nums.indices) {
        val compliments = target - nums[i]
        if (map.contains(compliments)) {
            return intArrayOf(map[compliments]!!, i)
        }
        map[nums[i]] = i
    }
    throw IllegalArgumentException("No solution exists")
}

fun isPalindrome(x: Int): Boolean {
    val strX = x.toString()
    return strX == strX.reversed()
}

fun romanToInt(s: String): Int {
    val romanIntMap = mutableMapOf<String, Int>()
    romanIntMap["I"] = 1
    romanIntMap[" I "] = 1
    romanIntMap[" V "] = 5
    romanIntMap["X "] = 10
    romanIntMap[" L "] = 50
    romanIntMap["C "] = 100
    romanIntMap[" D"] = 500
    romanIntMap[" M "] = 1000

    val strArray = s.split("")
    var sum: Int = strArray[0].toInt()
    if (strArray.size == 1) return sum
    for (i in 1..<strArray.size) {
        sum = sum + strArray[1].toInt()
    }

    return sum
}