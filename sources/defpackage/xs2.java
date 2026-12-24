package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
public abstract class xs2 extends Activity implements ma6, p46 {
    public final oa6 a = new oa6(this);

    @Override
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        if (cvc.d(decorView, keyEvent)) {
            return true;
        }
        return m5f.a(this, decorView, this, keyEvent);
    }

    @Override
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        if (cvc.d(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override
    public final boolean i(KeyEvent keyEvent) {
        keyEvent.getClass();
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = pm9.b;
        nm9.b(this);
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        oa6 oa6Var = this.a;
        oa6Var.d("setCurrentState");
        oa6Var.f(da6.c);
        super.onSaveInstanceState(bundle);
    }
}
