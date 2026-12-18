package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class ya3 extends gyb implements xz4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public ya3(Object obj, v03 v03Var, byte b) {
        super(1, v03Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final v03 create(v03 v03Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new ya3((u0b) obj, v03Var, (byte) 0);
            default:
                return new ya3((lc3) obj, v03Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        v03 v03Var = (v03) obj;
        switch (b) {
            case 0:
                return ((ya3) create(v03Var)).invokeSuspend(fscVar);
            default:
                return ((ya3) create(v03Var)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        r13 r13Var = r13.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                fsc fscVar = fsc.a;
                if (z) {
                    if (z) {
                        wjf.b(obj);
                        return fscVar;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                u0b u0bVar = (u0b) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) u0bVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = u0bVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) u0bVar.e.getValue()).getAll().isEmpty()) {
                        Context context = u0bVar.c;
                        String str2 = u0bVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            s0b.a(context, str2);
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
                    if (fscVar == r13Var) {
                        return r13Var;
                    }
                    return fscVar;
                }
                nn6.o("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        wjf.b(obj);
                        return obj;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                this.b = true;
                Object invoke = ((lc3) obj2).invoke(this);
                if (invoke == r13Var) {
                    return r13Var;
                }
                return invoke;
        }
    }
}
