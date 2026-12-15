package defpackage;

import android.widget.SeekBar;
public final class w17 implements SeekBar.OnSeekBarChangeListener {
    public final x17 a;

    public w17(x17 x17Var) {
        this.a = x17Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            j27 j27Var = (j27) seekBar.getTag();
            p17 p17Var = (p17) this.a.M.get(j27Var.c);
            if (p17Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p17Var.u(z2);
            }
            j27Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        x17 x17Var = this.a;
        if (x17Var.N != null) {
            x17Var.I.removeMessages(2);
        }
        x17Var.N = (j27) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
