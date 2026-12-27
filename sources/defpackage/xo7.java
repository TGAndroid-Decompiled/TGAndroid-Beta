package defpackage;

import android.app.Activity;
public final class xo7 implements Runnable {
    public final byte a;
    public final Activity b;
    public final df c;

    public xo7(Activity activity, df dfVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = dfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df dfVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        dfVar.dismiss();
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    if (!activity.isFinishing()) {
                        dfVar.dismiss();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
        }
    }
}
