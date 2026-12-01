package defpackage;

import android.widget.SeekBar;
public final class zy6 implements SeekBar.OnSeekBarChangeListener {
    public final az6 a;

    public zy6(az6 az6Var) {
        this.a = az6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            nz6 nz6Var = (nz6) seekBar.getTag();
            sy6 sy6Var = (sy6) this.a.M.get(nz6Var.c);
            if (sy6Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sy6Var.u(z2);
            }
            nz6Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        az6 az6Var = this.a;
        if (az6Var.N != null) {
            az6Var.I.removeMessages(2);
        }
        az6Var.N = (nz6) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
