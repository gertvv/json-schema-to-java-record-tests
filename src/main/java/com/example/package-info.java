@GenerateRecordsFromJsonSchemas(
  schemaRootFileLocations =
    @JsonSchemaFileLocation(
      moduleAndPackage = "com.example",
      relativeName = "outer.schema.json"
    )
)
package com.example;

import com.cosium.json_schema_to_java_record_api.GenerateRecordsFromJsonSchemas;
import com.cosium.json_schema_to_java_record_api.JsonSchemaFileLocation;
