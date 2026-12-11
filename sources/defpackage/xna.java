package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
public final class xna implements Runnable {
    public final byte a;
    public final ce[] b;
    public final int c;
    public final int d;

    public xna(ce[] ceVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = ceVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        ce[] ceVarArr = this.b;
        switch (b) {
            case 0:
                ce ceVar = ceVarArr[0];
                if (ceVar != null) {
                    ceVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            switch (r3) {
                                case 0:
                                    ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                                    return;
                                default:
                                    ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                                    return;
                            }
                        }
                    });
                    ceVarArr[0].show();
                    return;
                }
                return;
            default:
                ce ceVar2 = ceVarArr[0];
                if (ceVar2 != null) {
                    ceVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            switch (r3) {
                                case 0:
                                    ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                                    return;
                                default:
                                    ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                                    return;
                            }
                        }
                    });
                    ceVarArr[0].show();
                    return;
                }
                return;
        }
    }
}
