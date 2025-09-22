@GenerateRecordsFromJsonSchemas(
  schemaRootFileLocations =
    @JsonSchemaFileLocation(
      moduleAndPackage = "com.example",
      relativeName = "outer.schema.json"
    ),
  schemaConfigurations = {
    @JsonSchemaConfiguration(
      schemaId = "https://example.com/schema/inner.schema.json",
      javaTypeQualifiedName = "com.example.Inner"
    )
  }
)
package com.example;

import com.cosium.json_schema_to_java_record_api.GenerateRecordsFromJsonSchemas;
import com.cosium.json_schema_to_java_record_api.JsonSchemaConfiguration;
import com.cosium.json_schema_to_java_record_api.JsonSchemaFileLocation;
