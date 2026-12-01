package defpackage;

import android.widget.SeekBar;
public final class yy6 implements SeekBar.OnSeekBarChangeListener {
    public final zy6 a;

    public yy6(zy6 zy6Var) {
        this.a = zy6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            mz6 mz6Var = (mz6) seekBar.getTag();
            ry6 ry6Var = (ry6) this.a.M.get(mz6Var.c);
            if (ry6Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ry6Var.u(z2);
            }
            mz6Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        zy6 zy6Var = this.a;
        if (zy6Var.N != null) {
            zy6Var.I.removeMessages(2);
        }
        zy6Var.N = (mz6) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
