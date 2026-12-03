package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class x83 extends ulb implements nu4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public x83(Object obj, xy2 xy2Var, byte b) {
        super(1, xy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final xy2 create(xy2 xy2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new x83((dpa) obj, xy2Var, (byte) 0);
            default:
                return new x83((ka3) obj, xy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        xy2 xy2Var = (xy2) obj;
        switch (b) {
            case 0:
                return ((x83) create(xy2Var)).invokeSuspend(gfcVar);
            default:
                return ((x83) create(xy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        tz2 tz2Var = tz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                gfc gfcVar = gfc.a;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                        return gfcVar;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                dpa dpaVar = (dpa) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) dpaVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = dpaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) dpaVar.e.getValue()).getAll().isEmpty()) {
                        Context context = dpaVar.c;
                        String str2 = dpaVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            bpa.a(context, str2);
                        } else {
                            File file = new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), str2.concat(".xml"));
                            File file2 = new File(file.getPath() + ".bak");
                            file.delete();
                            file2.delete();
                        }
                    }
                    if (linkedHashSet != null) {
                        linkedHashSet.clear();
                    }
                    if (gfcVar == tz2Var) {
                        return tz2Var;
                    }
                    return gfcVar;
                }
                yt3.e("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                this.b = true;
                Object invoke = ((ka3) obj2).invoke(this);
                if (invoke == tz2Var) {
                    return tz2Var;
                }
                return invoke;
        }
    }
}
