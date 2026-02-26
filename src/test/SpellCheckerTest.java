package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Before;
import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	@Before
	public void setup() {
		SpellChcker checker = new SpellCheck();
	}

	// spellchecker should be able to tell us how many words it currently knows
	// about
	@Test
	void test() {
		// 2) call method being tested
		int numberOfWords = checker.getNumberOfWords();
		// 3) use assertions to verify results
		assertEquals(0, numberOfWords);
	}

	// number of words should go up when new word is added
	@Test
	void addWordTest() {
		int beforeAdd = checker.getNumberOfWords();
		checker.addWord("bat");
		int afterAdd = checker.getNumberOfWords();
		int diff = afterAdd - beforeAdd;

		assertEquals(1, diff);

	}

	// number of words should stay the same when a word that is added already exists
	@Test
	void addExistingWordTest() {
		// add the word initially
		check.addWord("bat");
		int beforeAdd = checker.getNumberOfWords();
		// add the word again
		checker.addWord("bat");
		int afterAdd = checker.getNumberOfWords();
		// there should be no change in the diff amount (should be 0)
		int diff = afterAdd - beforeAdd;

		assertEquals(0, diff);
	}

	// accept correct spelling and indicates that
	@Test
	void properCheck() {
		String input = "properly";
		boolean checkResult = checker.correctSpell(input);

		assertEquals(true, checkResult);

	}

	// accept incorrect spelling and indicates that
	@Test
	void incorrectCheck() {
		String input = "properrly";
		boolean checkResult = checker.correctSpell(input);

		assertEquals(false, input);
	}

	// should ignore how words are spelled
	@Test
	void capitalCheck() {
		String input = "proPerLY";
		boolean checkResult = checker.capitalCheck(input);

		assertEquals(true, input);
	}

	// should recommend a properly spelled word when given an imporper word
	@Test
	void recommendationCheckImproper() {
		String input = "bamk";
		// assuming that this method will check the input word if it's proper or not
		String checkResult = checker.closestWord(input);

		assertEquals("bank", checkResult);
	}

	// should return original word if spelled correctly
	@Test
	void recommendationCheckProper() {
		String input = "bank";
		String checkResult = checker.cloestWord(input);

		// the input is correctly spelled so would compare the input to the checkResult
		// string
		// since cloestWord should have returned the original word

		assertEquals(input, checkResult);
	}

	// ADDITIONAL FEATURES

	// should return false if user misses the apostrophe in the word when the
	// correct word in checker has apstrophe
	@Test
	void apostropheCheck() {
		String input = "hasnt";
		boolean checkResult = checker.apostropheChecker(input);

		assertEquals(false, checkResult);
	}

	// should return false for properly spelled bt spaces in the middle word
	@Test
	void spaceCheck() {
		String input = "proper ly";
		// the correctSpell method should also check for spaces in the words
		boolean checkResult = checker.correctSpell(input);

		assertEquals(false, input);
	}

}
