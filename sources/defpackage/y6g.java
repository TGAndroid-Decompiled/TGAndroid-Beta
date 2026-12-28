package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class y6g extends Fragment implements ba6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final an8 a = new an8();

    @Override
    public final void a(String str, x96 x96Var) {
        this.a.a(str, x96Var);
    }

    @Override
    public final x96 b(Class cls, String str) {
        return (x96) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (x96 x96Var : ((Map) this.a.b).values()) {
            x96Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (x96 x96Var : ((Map) this.a.b).values()) {
            x96Var.onActivityResult(i, i2, intent);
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
        an8 an8Var = this.a;
        an8Var.a = (byte) 5;
        for (x96 x96Var : ((Map) an8Var.b).values()) {
            x96Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        an8 an8Var = this.a;
        an8Var.a = (byte) 3;
        for (x96 x96Var : ((Map) an8Var.b).values()) {
            x96Var.onResume();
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
        an8 an8Var = this.a;
        an8Var.a = (byte) 2;
        for (x96 x96Var : ((Map) an8Var.b).values()) {
            x96Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        an8 an8Var = this.a;
        an8Var.a = (byte) 4;
        for (x96 x96Var : ((Map) an8Var.b).values()) {
            x96Var.onStop();
        }
    }
}
