package com.smartbank.suite;

import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.IncludeTags;

@Suite
@SelectPackages("com.smartbank")
@IncludeTags("slow")
public class SlowTests {
}
