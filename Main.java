public class Main {
public static void main(String[] args) {
new SubClass();
}
}
// SubClass()が呼ばれる
// SubClass()の中で this("B")が呼ばれる
// SubClass(String val) が実行される
// 最初に super(); が自動的に呼ばれる（明示していなくても）
// SuperClass() が実行されて "A" が表示される
// 親クラスの初期化が終わった後、System.out.println(val); が実行され "B" が表示される
// Javaの継承機構が「子クラスが作られる前に必ず親クラスを初期化する」というルールを持っている