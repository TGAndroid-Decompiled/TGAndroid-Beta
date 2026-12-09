package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class z77 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, r87 {
    public y77 a;
    public ee b;
    public fd6 c;

    @Override
    public final boolean I0(y77 y77Var) {
        return false;
    }

    @Override
    public final void e(y77 y77Var, boolean z) {
        ee eeVar;
        if ((z || y77Var == this.a) && (eeVar = this.b) != null) {
            eeVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        y77 y77Var = this.a;
        fd6 fd6Var = this.c;
        ed6 ed6Var = fd6Var.f;
        if (ed6Var == null) {
            ed6Var = new ed6(fd6Var);
            fd6Var.f = ed6Var;
        }
        y77Var.q(ed6Var.getItem(i), null, 0);
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        this.c.e(this.a, true);
    }

    @Override
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        y77 y77Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                y77Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return y77Var.performShortcut(i, keyEvent, 0);
    }
}
