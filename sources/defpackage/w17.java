package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class w17 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final ka7 e;

    public w17(Context context, ka7 ka7Var) {
        this.e = ka7Var;
        MediaController mediaController = new MediaController(context, ka7Var.b);
        this.a = mediaController;
        if (ka7Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new o63(this));
        }
    }
}
