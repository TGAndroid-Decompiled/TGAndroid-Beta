package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class wed extends Fragment implements i66 {
    public static final WeakHashMap b = new WeakHashMap();
    public final fj8 a = new fj8();

    @Override
    public final void a(String str, e66 e66Var) {
        this.a.a(str, e66Var);
    }

    @Override
    public final e66 b(Class cls, String str) {
        return (e66) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (e66 e66Var : ((Map) this.a.b).values()) {
            e66Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (e66 e66Var : ((Map) this.a.b).values()) {
            e66Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        fj8 fj8Var = this.a;
        fj8Var.a = (byte) 5;
        for (e66 e66Var : ((Map) fj8Var.b).values()) {
            e66Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        fj8 fj8Var = this.a;
        fj8Var.a = (byte) 3;
        for (e66 e66Var : ((Map) fj8Var.b).values()) {
            e66Var.onResume();
        }
    }

    @Override
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override
    public final void onStart() {
        super.onStart();
        fj8 fj8Var = this.a;
        fj8Var.a = (byte) 2;
        for (e66 e66Var : ((Map) fj8Var.b).values()) {
            e66Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        fj8 fj8Var = this.a;
        fj8Var.a = (byte) 4;
        for (e66 e66Var : ((Map) fj8Var.b).values()) {
            e66Var.onStop();
        }
    }
}
