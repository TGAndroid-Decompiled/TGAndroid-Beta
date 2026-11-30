package defpackage;

import android.widget.SeekBar;
public final class zw6 implements SeekBar.OnSeekBarChangeListener {
    public final ax6 a;

    public zw6(ax6 ax6Var) {
        this.a = ax6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        boolean z2;
        if (z) {
            nx6 nx6Var = (nx6) seekBar.getTag();
            sw6 sw6Var = (sw6) this.a.M.get(nx6Var.c);
            if (sw6Var != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sw6Var.u(z2);
            }
            nx6Var.j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        ax6 ax6Var = this.a;
        if (ax6Var.N != null) {
            ax6Var.I.removeMessages(2);
        }
        ax6Var.N = (nx6) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.a.I.sendEmptyMessageDelayed(2, 500L);
    }
}
