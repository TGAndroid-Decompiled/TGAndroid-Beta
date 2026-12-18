package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class z07 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final n97 e;

    public z07(Context context, n97 n97Var) {
        this.e = n97Var;
        MediaController mediaController = new MediaController(context, n97Var.b);
        this.a = mediaController;
        if (n97Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new n53(this));
        }
    }
}
