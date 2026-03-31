; src/test/java/test/test.clj
; (def-package "/folder/main.lsp")

(interface test
  (defvar abi 10)
  (defvar f "hello world")

(defmethod test.racoon []
  (println -t (this.abi.add? 201))
  (defvar f 200) ; cause error
  (defvar v f) ; does not cause error

))

(defun main [:args argv argc]
 (defobj :new test1 test)
 (display test1.abi)
 (test1.racoon "raju bhaji hero daa \t hero ")
  (return "hello world"))