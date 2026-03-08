class Game {
    private val wordBank = listOf(
        "KOTLIN",
        "PROGRAMMING",
        "VARIABLE",
        "FUNCTION",
        "OBJECT",
        "SOFTWARE ENGINEER"
    )
    private var strikes: Int = 0
    var secretWord: String = wordBank.random()
    var progress = mutableListOf<Char>()
    var stillPlaying = true
    val guessedLetters = mutableSetOf<Char>()
    val wrongGuesses = mutableSetOf<Char>()
    fun game(){

    }

    /****************
     * Start the game
     ***************/
    fun gameStart() {

        // Loop that goes until the game is done and the player is done
        while (stillPlaying) {
            reset()
            gameLoop()
            stillPlaying = getContinue()
        }

    }

    /********************
     *  Reset the game
     *******************/
    fun reset() {
        // Reset strikes, guesses, and progress
        setStrikes(0)
        clearGuesses()
        progress.clear()

        // Get a new secret word
        secretWord = wordBank.random()

        // Replace progress with spaces and underscores
        var it : Int = 0
        var end : Int = secretWord.length
        //progress = secretWord
        while (it < end) {
            if (secretWord[it] == ' '){
                progress.add(' ')
            }
            else {
                progress.add('_')
            }
            it++
        }
    }

    /*****************************
     * Main game loop
     *****************************/
    fun gameLoop() {
        // Loop while the game is running
        var gameRunning : Boolean = true
        while (gameRunning) {
            // Display important stuff
            drawHangman()
            displayProgress()

            // Get a new guess
            var guess = getGuess()

            // If the guess is incorrect, add a strike
            if (checkLetter(guess) == false) {
                setStrikes(1)
            }

            // See if a game end condition was met
            gameRunning = !(checkWin() || checkLose())
        }
    }

    /*****************************************************
     * Function for drawing the hangman ASCII
     **************************************************/
    fun drawHangman() {
        // Simple list to keep track of each stage
        val stages = listOf(
            """
           +---+
           |   |
               |
               |
               |
               |
        """,
            """
           +---+
           |   |
           O   |
               |
               |
               |
        """,
            """
           +---+
           |   |
           O   |
           |   |
               |
               |
        """,
            """
           +---+
           |   |
           O   |
          /|   |
               |
               |
        """,
            """
           +---+
           |   |
           O   |
          /|\  |
               |
               |
        """,
            """
           +---+
           |   |
           O   |
          /|\  |
          /    |
               |
        """,
            """
           +---+
           |   |
           O   |
          /|\  |
          / \  |
               |
        """
        )

        // The stage corresponds to how many strikes the player has
        println(stages[strikes])
    }

    /************************
     * Function for getting the amount of strikes
     **********************/
    fun getStrikes(): Int {
        return strikes;
    }

    /**************************
     * Function for setting strikes
     *****************************/
    fun setStrikes(value: Int) {
        // A 0 is a reset
        if (value == 0) {
            strikes = value
        }
        else {
            // Add 1 strike
            strikes += value;
        }
    }

    fun getGuess() : Char {
        // Loop until player gives a valid input
        while(true) {
            println("")
            print("Guess: ")
            // Get the input and set to upercase so we don't have to deal with lowercase
            var input = readln() ?: continue
            input = input.uppercase()
            // Check if a valid letter
            if (input.length == 1 && input >= "A" && input <= "Z") {
                // Turn into a char
                val guess = input[0]
                // Check if guess was already guessed
                if (guessedLetters.contains(guess)) {
                    println("You already guessed that letter.")
                }
                else {
                    // Add this letter to the list of guessed letters
                    updateGuessedLetters(guess)
                    return guess
                }
            }
            else {
                print("Invalid input. Please input a letter from A-Z")
            }

        }
        // We should never be here
        return '0'
    }

    /***********************************************************
     * function for checking if the letter is in the secret word
     **********************************************************/
    fun checkLetter(guess : Char) : Boolean {
        var letterFound : Boolean = false
        var it : Int = 0
        // Check every character in the secret word
        for (letter in secretWord) {
            if (letter == guess) {
                progress[it] = guess
                letterFound = true

            }
            it++
        }
        // If in the word
        if (letterFound) {
            println(guess + " is in the word!")
        }
        else {
            println(guess + " is not in the word.")
            // Add to the list of wrong guesses
            updateWrongGuesses(guess)
        }
        return letterFound
    }

    /***********************************
     * Update Guessed letters list
     ***********************************/
    fun updateGuessedLetters(letter : Char) {
        // Add to the list of guessed letters
        guessedLetters.add(letter)
    }
    /***********************************
     * Update Wrong letters list
     ***********************************/
    fun updateWrongGuesses(letter : Char) {
        // Add to the list of wrong letters
        wrongGuesses.add(letter)
    }

    /**************************************
     * Clear both lists
     *************************************/
    fun clearGuesses() {
        // Clears both list at the same time
        guessedLetters.clear()
        wrongGuesses.clear()
    }

    /************************************
     * Display current progress
     *************************************/
    fun displayProgress() {
        print("Secret Word: ")
        for (letter in progress) {
            // Print every letter
            print(letter)
        }
        println("")
        print("Wrong Guesses: ")
        for (letter in wrongGuesses) {
            // Print every wrong guess
            print(letter)

        }
    }

    /****************************************
     * Check Win condition
     *****************************************/
    fun checkWin() : Boolean {
        // Loop checking for any underscores. If present, game continues
        for (letter in progress) {
            if (letter == '_') {
                return false
            }

        }
        println("You Win!")
        return true
    }

    /****************************************
     * Check Lose condition
     *****************************************/
    fun checkLose() : Boolean {
        // Checks to see if player got 6 strikes
        if (getStrikes() >= 6) {
            println("You Lose!")
            return true
        }
        return false
    }

    /******************************************
     * See if player wants to play again function
     ********************************************/
    fun getContinue() : Boolean {
        // Loop until a valid response is given
        while(true) {
            println("Would you like to play again?")
            var input = readln() ?: continue
            input = input.uppercase()
            when (input) {
                "Y", "YES" -> return true
                "N", "NO" -> return false
            }
            print("Invalid input. Please input either Yes or No.")

        }
    }
}