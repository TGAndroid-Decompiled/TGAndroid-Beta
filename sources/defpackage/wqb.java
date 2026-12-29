package defpackage;

import org.telegram.messenger.a;
public final class wqb implements yz7, a08 {
    public final yqb a;

    @Override
    public final String b(int i) {
        return this.a.n[i];
    }

    @Override
    public final void f(c08 c08Var, int i) {
        yqb yqbVar = this.a;
        yqbVar.b();
        apa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", apa.n1).apply();
        yqbVar.invalidate();
        try {
            c08Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
