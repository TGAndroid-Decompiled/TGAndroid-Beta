package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class yv0 extends jl3 {
    public final boolean[] M4;
    public final uw0 N4;
    public final ww0 O4;

    public yv0(ww0 ww0Var, Bundle bundle, boolean[] zArr, uw0 uw0Var) {
        super(bundle);
        this.O4 = ww0Var;
        this.M4 = zArr;
        this.N4 = uw0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        JSONObject jSONObject;
        super.onFragmentDestroy();
        boolean[] zArr = this.M4;
        if (!zArr[0]) {
            zArr[0] = true;
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
                jSONObject = null;
            }
            this.O4.u(this.N4, "requested_chat_failed", jSONObject);
        }
    }
}
