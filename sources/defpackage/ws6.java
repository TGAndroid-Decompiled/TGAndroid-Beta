package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class ws6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final n17 e;

    public ws6(Context context, n17 n17Var) {
        this.e = n17Var;
        MediaController mediaController = new MediaController(context, n17Var.b);
        this.a = mediaController;
        if (n17Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new o33(this));
        }
    }
}
