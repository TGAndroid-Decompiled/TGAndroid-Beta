package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class yb3 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public yb3(DataSettingsActivity dataSettingsActivity, byte b) {
        this.a = b;
        this.b = dataSettingsActivity;
    }

    @Override
    public final void run() {
        ?? r9;
        byte b = this.a;
        DataSettingsActivity dataSettingsActivity = this.b;
        switch (b) {
            case 0:
                dataSettingsActivity.getMediaDataController().H(true);
                return;
            case 1:
                dataSettingsActivity.a0 = true;
                if (dataSettingsActivity.a != null && (r9 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.A0(r9 == true ? 1 : 0);
                    return;
                }
                return;
            default:
                x91.n0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                yb3 yb3Var = new yb3(dataSettingsActivity2, (byte) 1);
                an.i3(yb3Var, 100L);
                x91.l0(new z8e(dataSettingsActivity2, yb3Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
