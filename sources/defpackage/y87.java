package defpackage;

import android.widget.SeekBar;
public final class y87 implements SeekBar.OnSeekBarChangeListener {
    public final z87 a;

    public y87(z87 z87Var) {
        this.a = z87Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            l97 l97Var = (l97) seekBar.getTag();
            r87 r87Var = (r87) this.a.P.get(l97Var.c);
            if (r87Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r87Var.u(z2);
            }
            l97Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        z87 z87Var = this.a;
        if (z87Var.Q != null) {
            z87Var.L.removeMessages(2);
        }
        z87Var.Q = (l97) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.L.sendEmptyMessageDelayed(2, 500L);
    }
}
