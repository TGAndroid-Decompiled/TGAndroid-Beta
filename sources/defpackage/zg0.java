package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zg0 implements Runnable {
    public final byte a;
    public final krd b;
    public final Context c;

    public zg0(rq3 rq3Var, krd krdVar, Context context) {
        this.a = (byte) 1;
        this.b = krdVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        krd krdVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new mib(context, krdVar).show();
                return;
            case 1:
                df[] dfVarArr = new df[1];
                SpannableStringBuilder V2 = an.V2(an.M2(qo6.M0(2131754128, null), krdVar, new pk0(dfVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(V2);
                while (matcher.find()) {
                    V2.setSpan(new nm(dfVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                String M0 = qo6.M0(2131754127, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = V2;
                alertDialog$Builder.j(qo6.M0(2131754129, null), null);
                dfVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                pxe.X0(context, krdVar);
                return;
        }
    }

    public zg0(Context context, krd krdVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = krdVar;
    }
}
