package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class wfd extends Fragment implements d76 {
    public static final WeakHashMap b = new WeakHashMap();
    public final vj8 a = new vj8();

    @Override
    public final void a(String str, z66 z66Var) {
        this.a.a(str, z66Var);
    }

    @Override
    public final z66 b(Class cls, String str) {
        return (z66) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (z66 z66Var : ((Map) this.a.b).values()) {
            z66Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (z66 z66Var : ((Map) this.a.b).values()) {
            z66Var.onActivityResult(i, i2, intent);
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
        vj8 vj8Var = this.a;
        vj8Var.a = (byte) 5;
        for (z66 z66Var : ((Map) vj8Var.b).values()) {
            z66Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        vj8 vj8Var = this.a;
        vj8Var.a = (byte) 3;
        for (z66 z66Var : ((Map) vj8Var.b).values()) {
            z66Var.onResume();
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
        vj8 vj8Var = this.a;
        vj8Var.a = (byte) 2;
        for (z66 z66Var : ((Map) vj8Var.b).values()) {
            z66Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        vj8 vj8Var = this.a;
        vj8Var.a = (byte) 4;
        for (z66 z66Var : ((Map) vj8Var.b).values()) {
            z66Var.onStop();
        }
    }
}
