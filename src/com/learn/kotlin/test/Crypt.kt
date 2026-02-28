package com.learn.kotlin.test

import java.io.ByteArrayOutputStream
import java.security.SecureRandom
import java.security.spec.AlgorithmParameterSpec
import java.util.*
import javax.crypto.Cipher
import javax.crypto.SecretKey
import javax.crypto.ShortBufferException
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec

fun main() {
    val newResponse = "JCU46s5CD/Uui7y3sgT+10QPcjKtYseIlDvhVvF2NoAx9RIlnLyhMcupy2sPtnHAEVgF2w9CrAUPUaTxOOwpwqu5ZUXRM/GT7699ky2PN0FxgI9PCOQtiRHst29pnWIsRw9Flcpuic2cWDZVxdl7Pemhe0MZUw1movCAsodZws3FAwYKFSYmK45iNI5ILn7Vd9zcdxjFgIBgew689/0wAR/lQo72wCe0XXlB8flHQE5PSgY5rQ\u003d\u003d"
    val newOtherResponse = "EpXav3Cs81Dj5DnE5Q4nCLuTKW8bgn6L0p2XkkSCy+QK9LVuEMKLYYUv8a3rta/qjh6xtkFnhWgYlpoT7wrb+xE0rAf3I2GUOyEaoXIF4r7OqtN0D/3XqafjQ0zjzJrivQQvTj6ZFqV/fAoZX7CDPcot2AaWbimBFFALKEkq0DEZQccPd21h/uoti4hPMalOsE57ALb1vlSDo12J3nJDwz31OGQwCm1twHXn3voDpl3anm7vGqSyLg\u003d\u003d"
    val sendOtpResponse = "GI7i9T6Y6VkUXeR7S61B7V55nkuo6lNHdUtm3VJKs9q59/txh079xD3CVNbLNnFYkHJPpUzsRsY4osb4tMfXon4ih6rY7eDVPzrat6gkEL5B0g9B8F1pbyoG19aPPJbr9u6MZyAXxOR3mF1mZgIp84VLmh1Wqiz2EEQ/GGlTX9tzIQzzUwJ5T3Q/79TjN6bLbdpCjLj7k6rIjgUamj4XpHpbcnGhhsyzFH02uNoyX/+ZtArBafi7EHm+mrJXiWwStJLXbWAZVByMbGT0I8fXy942sw1AbFy9N7aazUh50P/wG4gJ/N3HQcuifVQt8lLPlXpWH/QhcttUuweAbgsxtS7KcmRTwsVLqhiDNSgaju9uwoeJygnttb3FeK1QGX8ai773R/dAFJrKRD3WBmFLMG1xHVDN7AFTL4Z5iH7TH2Re77yd1H4jm0RE/o8D/X4FgCzgdH41jrxdNtz5G1FaRhScF8Dh+qbm7CvklxU29c261p++j8/XlHUU8bBzY87MHBi3shfcZmCXGGWKBGTTDSfH7d5aGGlWGB9EGhDAkgJDqajOa4ntjlfz1tWU4L/WJO6GTVU8vIRJQU4Ja6Kg7jR2EbtznSe6W/ZPbjqrrYGwjEBLbZGmdvysaGT1l9akxpmBSgY+Sr6qjKtPfhfPsSg/q5rQ9Uowkke9xOhUeBA2gKQbI9RPnOoySVcGL9hfHnd7HD5NgaFEy8LwurN2KTFoLw4JQ5lcSw4WbD37yQhwNJd8dy2+rk810UJumxG/I9WI8C7z6hfI1vqQKe/bPeOpSQ0DAeyHyHtqqRiwSNCjevNRiydg5VBI7t17jA\u003d\u003d"
    val response = "3ETh9V2pOd6mfmeLCHjxa7jzWrkYOp4BSB5XcD3iQgX7GAmW9zgjhngA38LohSwGy/WGxcjHDnVzugmtd01FD1n7GV12kEg01+F+WH19+rltEUo+oipBKV1svEebezE/AX1lQtG0/deI+cPxiBo6/Bx8JjzG7bwY2ywwSg16mMsLEa+HJm6nNC72b8i5ILialQTQKvGFD23ivnbsiRXkBHx/vvqNDJWzIu12/4ZouQkw88rWAh8DGf2b4V9aA7aza2ITfpfgteY45qXJph9eis1Z0eSHYjp/Cw7G5yQWcedDH2iQ7+p6CVHjZVHWsaI/ojyuVXjwgp+Y1zt2Va1rjN75WA1HM/wEHkvpXj2TvJUf3x9fRVqYbkgynlcVw3jG85cyRiNeD1DZFQX14bxDFiTW+GE1Edh3VITX9J5RubcR10L+6gZYEPbnoBIIc6tYawEPnjQ+hIjzuBm/VZ9WA0KQwKM8INjXpvjEOPwMTEEbquOdTw2iWAGiip4Dn8lrwi+acHxNh8OAXWHuBwYXN+nvbez2bJxV39sclNZo30ZtBBXedEU/ImQXNTDfSDGoIQX+u1SWwCUAVI7AKojhdNOUipfnuw4Rp0NsuPyodnw1ce9tgR9dbejcGr8yiCw0LEYADfWHhVLfcrAmW6HvtJ67khi0GOQ+VeW4y8FnILyQfQ/WIsgFrij/KAhSCL0Pjguc9Q+1/F/9jQZUxPIYtBY5aa6OrMfpHAASt9heRBNxiDjwSsj0gT5Wmdv24uWy6bIsBGeMqj40RW26FozZFP3qMxj9Ao2mWPrxdQGj4MPrhuVJ/DnaZaLl3hIcuA\u003d\u003d"
    val anotherResponse = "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\u003d\u003d"
//    println(Crypt.decryptResponse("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"))
    println(Crypt.decryptResponse(newResponse))
//    println(Crypt.decryptResponse(sendOtpResponse))
//    println(Crypt.decryptResponse(newOtherResponse))
//    println(Crypt.decryptResponse(anotherResponse))
//    val panValue = "YUIsulXuRiOb++H+HAzEdIYXPoZP4gLqbwAZHPcUHiOl/8N3ytk="
//    val pan2 = "9HUYF4wt0eqeTMV6DkB65917mlA6nIYWqtk/Xg2lJ3nIheIHQuk="
//    println(Crypt.decryptResponse(panValue))
//    println(Crypt.decryptResponse(pan2))
//    val responseTwo = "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"
//    println(Crypt.decryptResponse(responseTwo))
//    val coins = intArrayOf(1, 2, 5)
//    val amount = 11
//    println(coinChange(coins, amount)) // Output: 3 (5 + 5 + 1)
//    topKFrequent(intArrayOf(1,1,1,2,2,3), k = 2).forEach(::println)
//    println(Crypt.decryptResponse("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\u003d"))
    println()

}

object Crypt {

    const val GCM_IV_LENGTH = 12
    const val GCM_TAG_LENGTH = 16
    const val AES_ENCRYPTION_DECRYPTION_ALGORITHM = "AES/GCM/NoPadding"
    const val AXIS_AES_ENCRYPTION_DECRYPTION_ALGORITHM = "AES/CBC/PKCS5PADDING"

    val secretKey by lazy {
        getSecretKeyFromString()
    }
    val axisSecretKey by lazy {
        getAxisSecretKeyFromString()
    }

    fun encryptRequest(strToEncrypt: String): String? {
        val iv = ByteArray(GCM_IV_LENGTH)
        SecureRandom().nextBytes(iv)

        try {
            val ivSpec = GCMParameterSpec(GCM_TAG_LENGTH * Byte.SIZE_BITS, iv)
            val cipher = Cipher.getInstance(AES_ENCRYPTION_DECRYPTION_ALGORITHM)
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec)
            val cipherText = cipher.doFinal(strToEncrypt.toByteArray(charset("UTF8")))
            /*  var ctLength = cipher.update(
                  input, 0, input.size,
                  cipherText, 0
              )*/
            val encryptedString = ByteArray(iv.size + cipherText.size)
            System.arraycopy(iv, 0, encryptedString, 0, iv.size)
            System.arraycopy(cipherText, 0, encryptedString, iv.size, cipherText.size)
            //  ctLength += cipher.doFinal(cipherText, ctLength)
            return String(
                Base64.getEncoder().encode(encryptedString)
            )
        } catch (e: Exception){
            e.printStackTrace()
        }
        return null
    }

    fun encryptCardDetailsRequest(strToEncrypt: String) : String? {
        val iv = ByteArray(GCM_TAG_LENGTH)
        SecureRandom().nextBytes(iv)

        try {
            val ivSpec: AlgorithmParameterSpec = IvParameterSpec(iv)
            //val ivSpec = GCMParameterSpec(GCM_TAG_LENGTH * Byte.SIZE, iv)
            val cipher = Cipher.getInstance(AXIS_AES_ENCRYPTION_DECRYPTION_ALGORITHM)
            cipher.init(Cipher.ENCRYPT_MODE, axisSecretKey, ivSpec)
            val cipherText = cipher.doFinal(strToEncrypt.toByteArray(charset("UTF8")))
            val os = ByteArrayOutputStream()
            os.write(iv)
            os.write(cipherText)
            val encryptedString = os.toByteArray()
            return String(
                Base64.getEncoder().encode(encryptedString)
            )
        } catch (e: Exception){
            e.printStackTrace()
        }
        return null
    }

    fun decryptResponse(strToDecrypt: String?): String? {
        try {
            val decoded: ByteArray = Base64.getDecoder().decode(strToDecrypt)
            val iv = decoded.copyOfRange(0, GCM_IV_LENGTH)
            val ivSpec = GCMParameterSpec(GCM_TAG_LENGTH * Byte.SIZE_BITS, iv)
            val cipher = Cipher.getInstance(AES_ENCRYPTION_DECRYPTION_ALGORITHM)
            cipher.init(Cipher.DECRYPT_MODE, secretKey, ivSpec)
            val cipherText =  cipher.doFinal(decoded, GCM_IV_LENGTH, decoded.size - GCM_IV_LENGTH)

            return String(cipherText, charset("UTF8"))
        } catch (e: ShortBufferException) {
            e.printStackTrace()
        }
        return null
    }

    private fun getSecretKeyFromString(): SecretKey {
        val decodedKey = Base64.getDecoder().decode("A7E6A6579C026E53CE528B1B11516806")
        return SecretKeySpec(decodedKey, 0, decodedKey.size, "AES")
    }

    private fun getAxisSecretKeyFromString(): SecretKey {
        val baos = ByteArrayOutputStream("A7E6A6579C026E53CE528B1B11516806".length/2)

        var i = 0
        while (i < "A7E6A6579C026E53CE528B1B11516806".length) {
            val output: String = "A7E6A6579C026E53CE528B1B11516806".substring(i, i + 2)
            val decimal = output.toInt(16)
            baos.write(decimal)
            i += 2
        }

        return SecretKeySpec(baos.toByteArray(), "AES")
    }


}

//Input: strs = ["eat","tea","tan","ate","nat","bat"]
//Output: [["bat"],["nat","tan"],["ate","eat","tea"]]

fun groupAnagrams(strs: Array<String>): List<List<String>> {
    val res = mutableMapOf<List<Int>, MutableList<String>>()

    for (s in strs) {
        "eat"
        val count = MutableList(26) { 0 }
        for (c in s) {
            count[c - 'a']++
        }
        println("Count -----------> $count")
//        if (res[count] == null) {
//            res[count] = mutableListOf(s)
//        } else {
//            res[count]?.add(s)
//        }
        res.getOrPut(count) { mutableListOf() }.add(s)
    }

    return res.values.toList()
}


//Top K frequent elements
//Input = [1,1,1,2,2,3]
//Output = [1,2]
//We will use bucket sort for this
fun topKFrequent(nums: IntArray, k: Int): IntArray {
    val count = mutableMapOf<Int, Int>()
    val freq = MutableList(nums.size + 1) { mutableListOf<Int>() }

    for (n in nums) {
        count[n] = count.getOrDefault(n, 0) + 1
    }

    println(count)
    for ((n, c) in count) {
        freq[c].add(n)
    }

    println(freq)
    val res = mutableListOf<Int>()
    for (i in freq.size - 1 downTo 0) {
        for (n in freq[i]) {
            res.add(n)
            if (res.size == k) {
                println(res)
                return res.toIntArray()
            }
        }
    }

    println(res)
    return res.toIntArray()
}

//Product of array except self
//Input: nums = [1,2,3,4]
//Output: [24,12,8,6]
fun productExceptSelf(nums: IntArray): IntArray {
    val result = IntArray(nums.size) { 1 }

    var prefix = 1

    for (i in nums.indices) {
        result[i] = prefix
        prefix *= nums[i]
    }

    var postfix = 1

    for (i in nums.size - 1 downTo 0) {
        result[i] *= postfix
        postfix *= nums[i]
    }

    return result
}

//Valid Sudoku
//Input: board =
//[["5","3",".",".","7",".",".",".","."]
//,["6",".",".","1","9","5",".",".","."]
//,[".","9","8",".",".",".",".","6","."]
//,["8",".",".",".","6",".",".",".","3"]
//,["4",".",".","8",".","3",".",".","1"]
//,["7",".",".",".","2",".",".",".","6"]
//,[".","6",".",".",".",".","2","8","."]
//,[".",".",".","4","1","9",".",".","5"]
//,[".",".",".",".","8",".",".","7","9"]]
//Output: true
fun isValidSudoku(board: Array<CharArray>): Boolean {
    val rows = Array(9) { mutableSetOf<Char>() }
    val cols = Array(9) { mutableSetOf<Char>() }
    val squares = Array(9) { mutableSetOf<Char>() }

    for (r in 0 until 9) {
        for (c in 0 until 9) {
            val value = board[r][c]
            if (value == '.') continue

            val squareIndex = (r / 3) * 3 + (c / 3)

            if (value in rows[r] || value in cols[c] || value in squares[squareIndex]) {
                return false
            }

            rows[r].add(value)
            cols[c].add(value)
            squares[squareIndex].add(value)
        }
    }

    return true
}

//659. Encode and Decode Strings
//Design an algorithm to encode a list of strings to a string. The encoded string is then
//sent over the network and is decoded back to the original list of strings
//Input = ["lint", "code", "love", "you"]
//Output = ["lint", "code", "love", "you"]
//Explanation:-
//One possible encode method is:- "lint:;code:;love:;you"
fun encode(strs: List<String>): String {
    // write your code here
    var result = ""
    for (s in strs) {
        result += "${s.length}#$s"
    }
    return result
}

fun decode(str: String): List<String> {
    // write your code here
    val res = mutableListOf<String>()
    var i = 0

    while (i < str.length) {
        var j = i
        while (str[j] != '#') {
            j++
        }

        val length = str.substring(i, j).toInt()
        val word = str.substring(j + 1, j + 1 + length)
        res.add(word)

        i = j + 1 + length
    }

    return res
}

//128. Longest Consecutive Sequence
//Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.
//You must write an algorithm that runs in O(n) time.
//Example 1:
//Input: nums = [100,4,200,1,3,2]
//Output: 4
//Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.
//Example 2:
//Input: nums = [0,3,7,2,5,8,4,6,0,1]
//Output: 9
fun longestConsecutive(nums: IntArray): Int {
    val numSet = nums.toSet()
    var longest = 0

    for (n in nums) {
        // check if it's the start of a sequence
        if (!numSet.contains(n - 1)) {
            var length = 0
            while (numSet.contains(n + length)) {
                length++
            }
            longest = maxOf(length, longest)
        }
    }
    return longest
}


//125. Valid Palindrome
//A phrase is a palindrome if, after converting all uppercase letters into
// lowercase letters and removing all non-alphanumeric characters,
// it reads the same forward and backward. Alphanumeric characters include letters and numbers.
//Given a string s, return true if it is a palindrome, or false otherwise.
//Example 1:
//Input: s = "A man, a plan, a canal: Panama"
//Output: true
//Explanation: "amanaplanacanalpanama" is a palindrome.
//Example 2:
//Input: s = "race a car"
//Output: false
//Explanation: "raceacar" is not a palindrome.
fun isPalindrome(s: String): Boolean {
    if (s.isEmpty() || s.length == 1) return true
    val filteredString = s.filter { it.isLetter() || it.isDigit() }
    println(filteredString)
    var reversedString = ""
    for (i in filteredString.length - 1 downTo 0) {
        reversedString += filteredString[i]
    }
    return s == reversedString
}

//Coin Change
fun coinChange(coins: IntArray, amount: Int): Int {
    val dp = IntArray(amount + 1) { amount + 1 } // initialize with "infinity"
    println("DP List -------> ${dp.toList()}")
    println()
    dp[0] = 0 // base case: 0 coins needed for amount 0
    println("Setting First dp[0] = 0")
    println()
    println("============================================================================")
    println()
    for (i in 1..amount) {
        println("Outer Loop i = $i =====================================>")
        println()
        for (coin in coins) {
            println("Inner Loop i = $i and Coin = $coin")
            println()
            println("If $i - $coin >= 0 ===> ${i - coin >= 0}")
            if (i - coin >= 0) {
                val min = minOf(dp[i], dp[i - coin] + 1)
                dp[i] = minOf(dp[i], dp[i - coin] + 1)
                println("Finding minimum ====> dp[i] = ${dp[i]} and dp[i - coin] + 1 = ${dp[i - coin] + 1}")
                println("Setting dp[$i] = $min")
                println()
            } else {
                println("Doing nothing")
                println()
            }
        }
    }
    println("============================================================================")
    println("Returning If dp[amount] > amount = ${dp[amount] > amount} then -1 else dp[amount] = ${dp[amount]}")
    return if (dp[amount] > amount) -1 else dp[amount]
}

//[1, 2, 2, 3, 3, 3, 4, 5]
fun removeDuplicates(nums: IntArray): Int {
    if (nums.isEmpty()) return 0
    var i = 0
    for (j in 1 until nums.size) {
        if (nums[j] != nums[i]) {
            i++
            nums[i] = nums[j]
        }
    }
    return i + 1
}


//abcabccbc
fun lengthOfLongestSubstring(s: String): Int {
    val seen = mutableSetOf<Char>() //______bc
    var left = 0 //7
    var maxLen = 0 //3

    for (right in s.indices) {
        while (s[right] in seen) {
            seen.remove(s[left])
            left++
        }
        seen.add(s[right])
        maxLen = maxOf(maxLen, right - left + 1)
    }
    return maxLen
}
