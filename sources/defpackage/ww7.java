package defpackage;

import java.lang.ref.WeakReference;
public final class ww7 implements tw7 {
    public final xw7 a;
    public final WeakReference b;
    public final int c;

    public ww7(xw7 xw7Var, tw7 tw7Var) {
        this.a = xw7Var;
        this.b = new WeakReference(tw7Var);
        this.c = System.identityHashCode(tw7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tw7 tw7Var = (tw7) this.b.get();
        if (tw7Var != null) {
            tw7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        tw7 tw7Var;
        if (this != obj) {
            if ((obj instanceof ww7) && (tw7Var = (tw7) this.b.get()) != null && tw7Var == ((ww7) obj).b.get()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
