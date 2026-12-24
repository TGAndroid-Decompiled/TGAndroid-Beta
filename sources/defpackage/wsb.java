package defpackage;

import org.telegram.messenger.a;
public final class wsb implements qz7, sz7 {
    public final ysb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void e(uz7 uz7Var, int i) {
        ysb ysbVar = this.a;
        ysbVar.b();
        hqa.o1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", hqa.o1).apply();
        ysbVar.invalidate();
        try {
            uz7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
