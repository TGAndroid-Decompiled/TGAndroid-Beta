package defpackage;

import android.widget.SeekBar;
public final class z17 implements SeekBar.OnSeekBarChangeListener {
    public final a27 a;

    public z17(a27 a27Var) {
        this.a = a27Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            m27 m27Var = (m27) seekBar.getTag();
            s17 s17Var = (s17) this.a.M.get(m27Var.c);
            if (s17Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                s17Var.u(z2);
            }
            m27Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        a27 a27Var = this.a;
        if (a27Var.N != null) {
            a27Var.I.removeMessages(2);
        }
        a27Var.N = (m27) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
