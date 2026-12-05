package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class w83 extends hnb implements vu4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public w83(Object obj, wy2 wy2Var, byte b) {
        super(1, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final wy2 create(wy2 wy2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new w83((kqa) obj, wy2Var, (byte) 0);
            default:
                return new w83((ja3) obj, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        wy2 wy2Var = (wy2) obj;
        switch (b) {
            case 0:
                return ((w83) create(wy2Var)).invokeSuspend(vgcVar);
            default:
                return ((w83) create(wy2Var)).invokeSuspend(vgcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                vgc vgcVar = vgc.a;
                if (z) {
                    if (z) {
                        e6f.b(obj);
                        return vgcVar;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                kqa kqaVar = (kqa) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) kqaVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = kqaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) kqaVar.e.getValue()).getAll().isEmpty()) {
                        Context context = kqaVar.c;
                        String str2 = kqaVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            iqa.a(context, str2);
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
                    if (vgcVar == sz2Var) {
                        return sz2Var;
                    }
                    return vgcVar;
                }
                zt3.d("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e6f.b(obj);
                        return obj;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                this.b = true;
                Object invoke = ((ja3) obj2).invoke(this);
                if (invoke == sz2Var) {
                    return sz2Var;
                }
                return invoke;
        }
    }
}
