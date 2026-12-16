package com.nitrogooglesso;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.NonNull;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import com.facebook.react.TurboReactPackage;
import com.margelo.nitro.core.HybridObject;
import com.margelo.nitro.nitrogooglesso.NitroGoogleSsoOnLoad;

import java.util.HashMap;
import java.util.function.Supplier;

class NitroGoogleSsoPackage extends TurboReactPackage {
    override fun getModule(name: String, reactContext: ReactApplicationContext): NativeModule? = null
   
    override fun getReactModuleInfoProvider(): ReactModuleInfoProvider = ReactModuleInfoProvider { emptyMap() }

    companion object {
        init {
            NitroGoogleSsoOnLoad.initializeNative();
        }
    }
}
