# 📚 String Calculator TDD Kata - Complete Index

Welcome! This is your navigation hub for the String Calculator TDD Kata project.

## 🎯 Start Here

**New to the project?** Follow this order:
1. 📖 [README.md](README.md) - Project overview and features
2. ⚡ [QUICK-START.md](QUICK-START.md) - Get up and running in 5 minutes
3. 📝 [GIT-COMMIT-GUIDE.md](GIT-COMMIT-GUIDE.md) - Follow TDD workflow
4. 📊 [PROJECT-SUMMARY.md](PROJECT-SUMMARY.md) - Complete project details

## 📁 File Navigator

### 📖 Documentation Files

| File | Purpose | Read Time |
|------|---------|-----------|
| **README.md** | Main documentation, features, usage examples | 10 min |
| **QUICK-START.md** | Fast setup, common commands, troubleshooting | 5 min |
| **GIT-COMMIT-GUIDE.md** | TDD commit workflow, step-by-step guide | 15 min |
| **PROJECT-SUMMARY.md** | Architecture, metrics, deliverables | 10 min |
| **INDEX.md** | This file - navigation hub | 2 min |

### 💻 Source Code Files

#### Main Classes (src/main/java/com/tdd/stringcalculator/)

| File | Lines | Purpose | Key Methods |
|------|-------|---------|-------------|
| **StringCalculator.java** | ~25 | Main entry point | `add(String)` |
| **DelimiterParser.java** | ~35 | Parse delimiters | `parse(String)` |
| **ParsedInput.java** | ~20 | Data holder | getters |
| **NumberProcessor.java** | ~50 | Process numbers | `processAndSum()` |
| **Main.java** | ~70 | Demo runner | `main()` |

#### Test Classes (src/test/java/com/tdd/stringcalculator/)

| File | Tests | Purpose | Focus Area |
|------|-------|---------|------------|
| **StringCalculatorBasicTest.java** | 4 | Step 1 | Empty, single, two numbers |
| **StringCalculatorMultipleNumbersTest.java** | 4 | Step 2 | Any amount of numbers |
| **StringCalculatorNewlineDelimiterTest.java** | 4 | Step 3 | Newline support |
| **StringCalculatorCustomDelimiterTest.java** | 6 | Step 4 | Custom delimiters |
| **StringCalculatorNegativeNumbersTest.java** | 6 | Step 5 | Negative validation |
| **StringCalculatorTestSuite.java** | - | All | Run all tests |

### ⚙️ Configuration Files

| File | Purpose |
|------|---------|
| **pom.xml** | Maven configuration, dependencies |
| **.gitignore** | Git exclusion rules |
| **setup.sh** | Project setup script |

## 🎓 Learning Paths

### Path 1: Quick User (30 minutes)
1. Read: QUICK-START.md
2. Run: `mvn test`
3. Run: `mvn exec:java -Dexec.mainClass="com.tdd.stringcalculator.Main"`
4. Explore: Test results and coverage

### Path 2: Understanding TDD (1 hour)
1. Read: README.md
2. Read: GIT-COMMIT-GUIDE.md
3. Study: Test files (read all 6)
4. Study: Implementation files (read all 5)
5. Practice: Follow TDD cycle yourself

### Path 3: Deep Dive (2+ hours)
1. Read: All documentation
2. Study: Complete codebase
3. Practice: Recreate from scratch using TDD
4. Experiment: Add new features
5. Refactor: Try different designs

## 🚀 Quick Actions

### For Setup
```bash
# See: QUICK-START.md
cd string-calculator
mvn clean compile
mvn test
```

### For Development
```bash
# See: GIT-COMMIT-GUIDE.md
# Follow RED-GREEN-REFACTOR cycle
git add <test-file>
git commit -m "RED: Add test for X"
git add <impl-file>
git commit -m "GREEN: Implement X"
```

### For Testing
```bash
# See: README.md - Testing section
mvn test                                    # All tests
mvn test -Dtest=StringCalculatorBasicTest  # Specific class
mvn clean test                              # With coverage
```

## 📊 Project Statistics

- **Total Files**: 16 (11 Java + 5 docs)
- **Main Classes**: 5
- **Test Classes**: 6
- **Test Cases**: 24
- **Documentation Pages**: 5
- **Lines of Code**: ~400
- **Expected Commits**: 25-30

## 🎯 Feature Checklist

- [x] Empty string returns 0
- [x] Single number
- [x] Two numbers
- [x] Multiple numbers (any amount)
- [x] Newline delimiter
- [x] Custom delimiters
- [x] Negative number validation
- [x] Multiple negatives in exception
- [x] Demo application
- [x] Test suite

## 🔍 Find What You Need

### Looking for...
- **How to setup?** → QUICK-START.md
- **How TDD works here?** → GIT-COMMIT-GUIDE.md
- **What features exist?** → README.md
- **Architecture details?** → PROJECT-SUMMARY.md
- **Test examples?** → Any *Test.java file
- **Usage examples?** → README.md or Main.java

### Want to...
- **Run tests?** → `mvn test` (see QUICK-START.md)
- **See demo?** → `mvn exec:java -Dexec.mainClass="com.tdd.stringcalculator.Main"`
- **Check coverage?** → `mvn clean test` then open `target/site/jacoco/index.html`
- **Follow TDD?** → GIT-COMMIT-GUIDE.md
- **Understand design?** → PROJECT-SUMMARY.md → Architecture section

## 📸 Visual Assets

Screenshots should be placed in `screenshots/` folder:
- `test-results.png` - All tests passing
- `coverage-report.png` - JaCoCo coverage
- `project-structure.png` - IDE view
- `commit-history.png` - Git log
- `demo-output.png` - Main program output

## 🎨 Project Highlights

### What Makes This Special?
1. ✅ **Proper TDD** - Visible in commit history
2. ✅ **Clean Architecture** - SOLID principles
3. ✅ **Separated Tests** - Each feature has its own test file
4. ✅ **Modular Design** - 5 focused classes
5. ✅ **Complete Docs** - 5 comprehensive guides
6. ✅ **Easy Setup** - Scripts and quick-start
7. ✅ **Production Ready** - Error handling, validation

## 🤝 For Reviewers

### What to Check
1. **Commit History** - Shows TDD progression
2. **Test Coverage** - Should be >95%
3. **Code Quality** - Clean, readable, well-organized
4. **Documentation** - Complete and clear
5. **Tests Pass** - All 24 tests green

### Where to Look
- TDD Evidence: `git log --oneline`
- Test Results: Run `mvn test`
- Coverage: `target/site/jacoco/index.html`
- Architecture: PROJECT-SUMMARY.md
- Examples: README.md or Main.java

## 💡 Pro Tips

1. **Start Small**: Begin with QUICK-START.md
2. **Follow Order**: README → QUICK-START → GIT-COMMIT
3. **Run Tests Often**: See it work in action
4. **Study Tests First**: They show intent
5. **Use readme**: Come back here when lost

## 📞 Need Help?

1. Check QUICK-START.md troubleshooting section
2. Review relevant documentation file
3. Check test files for usage examples
4. Review commit history for progression
5. Run `mvn test -X` for verbose output

## ✨ Quick Reference Card

```
┌─────────────────────────────────────────────┐
│  STRING CALCULATOR - QUICK REFERENCE        │
├─────────────────────────────────────────────┤
│  SETUP:     mvn clean compile               │
│  TEST:      mvn test                        │
│  DEMO:      mvn exec:java ...              │
│  COVERAGE:  mvn clean test                  │
├─────────────────────────────────────────────┤
│  TESTS:     24 tests in 6 classes          │
│  CLASSES:   5 main + 6 test                │
│  COVERAGE:  >95% target                    │
└─────────────────────────────────────────────┘
```

---

**Navigation Tip**: Bookmark this page! It's your map to the entire project.

**Ready to dive in?** Start with → [QUICK-START.md](QUICK-START.md) 🚀