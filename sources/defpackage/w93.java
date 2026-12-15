package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class w93 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public w93(DataSettingsActivity dataSettingsActivity, byte b) {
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
                dataSettingsActivity.getMediaDataController().G(true);
                return;
            case 1:
                dataSettingsActivity.X = true;
                if (dataSettingsActivity.a != null && (r9 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.t0(r9 == true ? 1 : 0);
                    return;
                }
                return;
            default:
                l81.k0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                w93 w93Var = new w93(dataSettingsActivity2, (byte) 1);
                bm.g3(w93Var, 100L);
                l81.e0(new zec(dataSettingsActivity2, w93Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
